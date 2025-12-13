package com.tms.ecommerce.auth.service;

import com.tms.ecommerce.auth.dto.CreateRoleRequest;
import com.tms.ecommerce.auth.dto.PermissionDTO;
import com.tms.ecommerce.auth.dto.RoleDTO;
import com.tms.ecommerce.auth.entity.Permission;
import com.tms.ecommerce.auth.entity.PermissionType;
import com.tms.ecommerce.auth.entity.Role;
import com.tms.ecommerce.auth.repository.PermissionRepository;
import com.tms.ecommerce.auth.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Service for managing roles and their permissions
 */
@Service
@RequiredArgsConstructor
@Transactional
public class RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    /**
     * Get all roles with their permissions
     */
    @Transactional(readOnly = true)
    public List<RoleDTO> getAllRoles() {
        return roleRepository.findAllWithPermissions()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get role by ID
     */
    @Transactional(readOnly = true)
    public RoleDTO getRoleById(Long id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found with id: " + id));
        return toDTO(role);
    }

    /**
     * Get role by name
     */
    @Transactional(readOnly = true)
    public Role getRoleByName(String name) {
        return roleRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException("Role not found: " + name));
    }

    /**
     * Create a new role
     */
    public RoleDTO createRole(CreateRoleRequest request) {
        // Check if role already exists
        if (roleRepository.existsByName(request.getName())) {
            throw new RuntimeException("Role already exists: " + request.getName());
        }

        Role role = Role.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();

        // Add permissions if provided
        if (request.getPermissions() != null && !request.getPermissions().isEmpty()) {
            Set<Permission> permissions = request.getPermissions().stream()
                    .map(permissionType -> permissionRepository.findByName(permissionType)
                            .orElseThrow(() -> new RuntimeException("Permission not found: " + permissionType)))
                    .collect(Collectors.toSet());
            role.setPermissions(permissions);
        }

        Role savedRole = roleRepository.save(role);
        return toDTO(savedRole);
    }

    /**
     * Update an existing role
     */
    public RoleDTO updateRole(Long id, CreateRoleRequest request) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found with id: " + id));

        role.setDescription(request.getDescription());

        // Update permissions if provided
        if (request.getPermissions() != null) {
            Set<Permission> permissions = request.getPermissions().stream()
                    .map(permissionType -> permissionRepository.findByName(permissionType)
                            .orElseThrow(() -> new RuntimeException("Permission not found: " + permissionType)))
                    .collect(Collectors.toSet());
            role.setPermissions(permissions);
        }

        Role updatedRole = roleRepository.save(role);
        return toDTO(updatedRole);
    }

    /**
     * Delete a role
     */
    public void deleteRole(Long id) {
        if (!roleRepository.existsById(id)) {
            throw new RuntimeException("Role not found with id: " + id);
        }
        roleRepository.deleteById(id);
    }

    /**
     * Add permission to role
     */
    public RoleDTO addPermissionToRole(Long roleId, PermissionType permissionType) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found with id: " + roleId));

        Permission permission = permissionRepository.findByName(permissionType)
                .orElseThrow(() -> new RuntimeException("Permission not found: " + permissionType));

        role.addPermission(permission);
        Role updatedRole = roleRepository.save(role);
        return toDTO(updatedRole);
    }

    /**
     * Remove permission from role
     */
    public RoleDTO removePermissionFromRole(Long roleId, Long permissionId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found with id: " + roleId));

        Permission permission = permissionRepository.findById(permissionId)
                .orElseThrow(() -> new RuntimeException("Permission not found with id: " + permissionId));

        role.removePermission(permission);
        Role updatedRole = roleRepository.save(role);
        return toDTO(updatedRole);
    }

    /**
     * Convert Role entity to DTO
     */
    private RoleDTO toDTO(Role role) {
        Set<PermissionDTO> permissionDTOs = role.getPermissions().stream()
                .map(permission -> PermissionDTO.builder()
                        .id(permission.getId())
                        .name(permission.getName().name())
                        .description(permission.getDescription())
                        .build())
                .collect(Collectors.toSet());

        return RoleDTO.builder()
                .id(role.getId())
                .name(role.getName())
                .description(role.getDescription())
                .permissions(permissionDTOs)
                .build();
    }
}
