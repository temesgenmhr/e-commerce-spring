package com.tms.ecommerce.auth.repository;

import com.tms.ecommerce.auth.entity.Permission;
import com.tms.ecommerce.auth.entity.PermissionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {

    /**
     * Find a permission by its name
     */
    Optional<Permission> findByName(PermissionType name);

    /**
     * Find all permissions by their names
     */
    List<Permission> findAllByNameIn(List<PermissionType> names);

    /**
     * Check if a permission exists by name
     */
    boolean existsByName(PermissionType name);
}
