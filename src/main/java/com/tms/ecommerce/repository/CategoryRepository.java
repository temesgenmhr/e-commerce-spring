package com.tms.ecommerce.repository;

import com.tms.ecommerce.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
	boolean existsByParent(Category parent);
}
