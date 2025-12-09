package com.tms.ecommerce.wishlist.repository;

import com.tms.ecommerce.wishlist.entity.Wishlist;
import com.tms.ecommerce.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {
    Optional<Wishlist> findByUser(User user);
}
