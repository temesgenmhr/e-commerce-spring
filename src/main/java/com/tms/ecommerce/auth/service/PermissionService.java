package com.tms.ecommerce.auth.service;

import com.tms.ecommerce.auth.dto.PermissionDTO;
import com.tms.ecommerce.auth.entity.Permission;
import com.tms.ecommerce.auth.entity.PermissionType;
import com.tms.ecommerce.auth.repository.PermissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for managing permissions
 */
@Service
@RequiredArgsConstructor
@Transactional
public class PermissionService {

    private final PermissionRepository permissionRepository;

    /**
     * Get all available permissions
     */
    @Transactional(readOnly = true)
    public List<PermissionDTO> getAllPermissions() {
        return permissionRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get permission by name
     */
    @Transactional(readOnly = true)
    public Permission getPermissionByName(PermissionType name) {
        return permissionRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException("Permission not found: " + name));
    }

    /**
     * Check if permission exists
     */
    @Transactional(readOnly = true)
    public boolean exists(PermissionType name) {
        return permissionRepository.existsByName(name);
    }

    /**
     * Convert Permission entity to DTO
     */
    private PermissionDTO toDTO(Permission permission) {
        return PermissionDTO.builder()
                .id(permission.getId())
                .name(permission.getName().name())
                .description(permission.getDescription())
                .build();
    }
}
