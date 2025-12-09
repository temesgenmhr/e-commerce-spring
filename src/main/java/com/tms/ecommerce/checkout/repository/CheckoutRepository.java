package com.tms.ecommerce.checkout.repository;

import com.tms.ecommerce.checkout.entity.Checkout;
import com.tms.ecommerce.auth.entity.User;
import com.tms.ecommerce.order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface CheckoutRepository extends JpaRepository<Checkout, Long> {
    Optional<Checkout> findByOrder(Order order);
    List<Checkout> findByUser(User user);
}
