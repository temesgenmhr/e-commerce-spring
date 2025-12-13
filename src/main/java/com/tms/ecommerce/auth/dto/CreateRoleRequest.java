package com.tms.ecommerce.auth.dto;

import com.tms.ecommerce.auth.entity.PermissionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

/**
 * Request DTO for creating a new role
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateRoleRequest {
    private String name;
    private String description;
    private Set<PermissionType> permissions;
}
