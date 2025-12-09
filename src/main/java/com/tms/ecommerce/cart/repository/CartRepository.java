package com.tms.ecommerce.cart.repository;

import com.tms.ecommerce.cart.entity.Cart;
import com.tms.ecommerce.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);
}
