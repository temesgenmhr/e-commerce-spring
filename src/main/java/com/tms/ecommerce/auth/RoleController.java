package com.tms.ecommerce.auth;

import com.tms.ecommerce.auth.dto.CreateRoleRequest;
import com.tms.ecommerce.auth.dto.PermissionDTO;
import com.tms.ecommerce.auth.dto.RoleDTO;
import com.tms.ecommerce.auth.entity.PermissionType;
import com.tms.ecommerce.auth.service.PermissionService;
import com.tms.ecommerce.auth.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for managing roles and permissions
 * Restricted to users with appropriate permissions
 */
@RestController
@RequestMapping("/api/v1/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;
    private final PermissionService permissionService;

    /**
     * Get all roles
     */
    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_READ')")
    public ResponseEntity<List<RoleDTO>> getAllRoles() {
        return ResponseEntity.ok(roleService.getAllRoles());
    }

    /**
     * Get role by ID
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_READ')")
    public ResponseEntity<RoleDTO> getRoleById(@PathVariable Long id) {
        return ResponseEntity.ok(roleService.getRoleById(id));
    }

    /**
     * Create a new role
     */
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_CREATE')")
    public ResponseEntity<RoleDTO> createRole(@RequestBody CreateRoleRequest request) {
        RoleDTO created = roleService.createRole(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Update an existing role
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_UPDATE')")
    public ResponseEntity<RoleDTO> updateRole(@PathVariable Long id,
            @RequestBody CreateRoleRequest request) {
        return ResponseEntity.ok(roleService.updateRole(id, request));
    }

    /**
     * Delete a role
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_DELETE')")
    public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
        roleService.deleteRole(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Add permission to role
     */
    @PostMapping("/{id}/permissions/{permissionType}")
    @PreAuthorize("hasAuthority('ROLE_UPDATE')")
    public ResponseEntity<RoleDTO> addPermissionToRole(@PathVariable Long id,
            @PathVariable PermissionType permissionType) {
        return ResponseEntity.ok(roleService.addPermissionToRole(id, permissionType));
    }

    /**
     * Remove permission from role
     */
    @DeleteMapping("/{id}/permissions/{permissionId}")
    @PreAuthorize("hasAuthority('ROLE_UPDATE')")
    public ResponseEntity<RoleDTO> removePermissionFromRole(@PathVariable Long id,
            @PathVariable Long permissionId) {
        return ResponseEntity.ok(roleService.removePermissionFromRole(id, permissionId));
    }

    /**
     * Get all available permissions
     */
    @GetMapping("/permissions")
    @PreAuthorize("hasAuthority('PERMISSION_READ')")
    public ResponseEntity<List<PermissionDTO>> getAllPermissions() {
        return ResponseEntity.ok(permissionService.getAllPermissions());
    }
}
