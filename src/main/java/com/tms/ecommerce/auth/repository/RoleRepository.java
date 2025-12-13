package com.tms.ecommerce.auth.repository;

import com.tms.ecommerce.auth.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    /**
     * Find a role by its name
     */
    Optional<Role> findByName(String name);

    /**
     * Find all roles by their names
     */
    List<Role> findAllByNameIn(List<String> names);

    /**
     * Check if a role exists by name
     */
    boolean existsByName(String name);

    /**
     * Find all roles with their permissions eagerly loaded
     */
    @Query("SELECT DISTINCT r FROM Role r LEFT JOIN FETCH r.permissions")
    List<Role> findAllWithPermissions();
}
