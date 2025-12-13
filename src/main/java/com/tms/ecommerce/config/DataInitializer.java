package com.tms.ecommerce.config;

import com.tms.ecommerce.auth.entity.Permission;
import com.tms.ecommerce.auth.entity.PermissionType;
import com.tms.ecommerce.auth.entity.Role;
import com.tms.ecommerce.auth.entity.User;
import com.tms.ecommerce.auth.entity.UserRole;
import com.tms.ecommerce.auth.repository.PermissionRepository;
import com.tms.ecommerce.auth.repository.RoleRepository;
import com.tms.ecommerce.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Initializes database with default roles, permissions, and migrates existing
 * users
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final PermissionRepository permissionRepository;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        log.info("Starting RBAC data initialization...");

        // Step 1: Initialize all permissions
        initializePermissions();

        // Step 2: Create default roles
        initializeRoles();

        // Step 3: Migrate existing users
        migrateExistingUsers();

        // Step 4: Create default admin if none exists
        createDefaultAdminIfNeeded();

        log.info("RBAC data initialization completed successfully");
    }

    private void initializePermissions() {
        log.info("Initializing permissions...");

        for (PermissionType permissionType : PermissionType.values()) {
            if (!permissionRepository.existsByName(permissionType)) {
                Permission permission = Permission.builder()
                        .name(permissionType)
                        .description(getPermissionDescription(permissionType))
                        .build();
                permissionRepository.save(permission);
                log.debug("Created permission: {}", permissionType);
            }
        }

        log.info("Permissions initialized: {} total", permissionRepository.count());
    }

    private void initializeRoles() {
        log.info("Initializing roles...");

        // Create SUPER_ADMIN role with all permissions
        createRoleIfNotExists("SUPER_ADMIN", "Super administrator with all permissions",
                Arrays.asList(PermissionType.values()));

        // Create ADMIN role with management permissions
        createRoleIfNotExists("ADMIN", "Administrator with product and order management",
                Arrays.asList(
                        PermissionType.PRODUCT_CREATE, PermissionType.PRODUCT_READ,
                        PermissionType.PRODUCT_UPDATE, PermissionType.PRODUCT_DELETE,
                        PermissionType.CATEGORY_CREATE, PermissionType.CATEGORY_READ,
                        PermissionType.CATEGORY_UPDATE, PermissionType.CATEGORY_DELETE,
                        PermissionType.ORDER_READ, PermissionType.ORDER_UPDATE,
                        PermissionType.ORDER_STATUS_UPDATE, PermissionType.USER_READ));

        // Create CUSTOMER role with shopping permissions
        createRoleIfNotExists("CUSTOMER", "Customer with shopping capabilities",
                Arrays.asList(
                        PermissionType.PRODUCT_READ, PermissionType.CATEGORY_READ,
                        PermissionType.ORDER_CREATE, PermissionType.ORDER_READ,
                        PermissionType.CART_MANAGE, PermissionType.WISHLIST_MANAGE,
                        PermissionType.PAYMENT_PROCESS, PermissionType.CHECKOUT_COMPLETE));

        // Create VENDOR role for future expansion
        createRoleIfNotExists("VENDOR", "Vendor with product management for own products",
                Arrays.asList(
                        PermissionType.PRODUCT_CREATE, PermissionType.PRODUCT_READ,
                        PermissionType.PRODUCT_UPDATE, PermissionType.ORDER_READ));

        log.info("Roles initialized: {} total", roleRepository.count());
    }

    private void createRoleIfNotExists(String roleName, String description, List<PermissionType> permissionTypes) {
        if (!roleRepository.existsByName(roleName)) {
            Set<Permission> permissions = permissionTypes.stream()
                    .map(pt -> permissionRepository.findByName(pt)
                            .orElseThrow(() -> new RuntimeException("Permission not found: " + pt)))
                    .collect(Collectors.toSet());

            Role role = Role.builder()
                    .name(roleName)
                    .description(description)
                    .permissions(permissions)
                    .build();

            roleRepository.save(role);
            log.info("Created role: {} with {} permissions", roleName, permissions.size());
        }
    }

    private void migrateExistingUsers() {
        log.info("Migrating existing users to RBAC system...");

        List<User> users = userRepository.findAll();
        int migratedCount = 0;

        for (User user : users) {
            // Skip if user already has new roles assigned
            if (!user.getRoles().isEmpty()) {
                continue;
            }

            // Migrate based on legacy role
            if (user.getRole() != null) {
                String roleName = user.getRole() == UserRole.ADMIN ? "ADMIN" : "CUSTOMER";
                Role role = roleRepository.findByName(roleName)
                        .orElseThrow(() -> new RuntimeException("Role not found: " + roleName));

                user.addRole(role);
                userRepository.save(user);
                migratedCount++;
                log.debug("Migrated user {} to role {}", user.getEmail(), roleName);
            }
        }

        log.info("Migrated {} users to RBAC system", migratedCount);
    }

    private void createDefaultAdminIfNeeded() {
        log.info("Checking for default admin user...");

        // Check if any super admin exists
        Role superAdminRole = roleRepository.findByName("SUPER_ADMIN")
                .orElseThrow(() -> new RuntimeException("SUPER_ADMIN role not found"));

        boolean adminExists = userRepository.findAll().stream()
                .anyMatch(user -> user.getRoles().contains(superAdminRole));

        if (!adminExists) {
            log.info("No super admin found. Creating default admin...");

            User admin = User.builder()
                    .firstName("Super")
                    .lastName("Admin")
                    .email("admin@ecommerce.com")
                    .password(passwordEncoder.encode("admin123"))
                    .enabled(true)
                    .accountLocked(false)
                    .role(UserRole.ADMIN) // Set legacy role for backward compatibility
                    .build();

            admin.addRole(superAdminRole);
            userRepository.save(admin);

            log.warn("Created default admin user: admin@ecommerce.com / admin123");
            log.warn("IMPORTANT: Please change the default admin password immediately!");
        }
    }

    private String getPermissionDescription(PermissionType permissionType) {
        return switch (permissionType) {
            case PRODUCT_CREATE -> "Create new products";
            case PRODUCT_READ -> "View products";
            case PRODUCT_UPDATE -> "Update existing products";
            case PRODUCT_DELETE -> "Delete products";
            case CATEGORY_CREATE -> "Create product categories";
            case CATEGORY_READ -> "View categories";
            case CATEGORY_UPDATE -> "Update categories";
            case CATEGORY_DELETE -> "Delete categories";
            case ORDER_CREATE -> "Create orders";
            case ORDER_READ -> "View orders";
            case ORDER_UPDATE -> "Update orders";
            case ORDER_DELETE -> "Cancel orders";
            case ORDER_STATUS_UPDATE -> "Update order status";
            case USER_CREATE -> "Create new users";
            case USER_READ -> "View user information";
            case USER_UPDATE -> "Update user information";
            case USER_DELETE -> "Delete users";
            case USER_ROLE_ASSIGN -> "Assign roles to users";
            case CART_MANAGE -> "Manage shopping cart";
            case WISHLIST_MANAGE -> "Manage wishlist";
            case PAYMENT_PROCESS -> "Process payments";
            case CHECKOUT_COMPLETE -> "Complete checkout";
            case ROLE_CREATE -> "Create new roles";
            case ROLE_READ -> "View roles";
            case ROLE_UPDATE -> "Update roles";
            case ROLE_DELETE -> "Delete roles";
            case PERMISSION_READ -> "View permissions";
        };
    }
}
