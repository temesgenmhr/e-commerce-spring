package com.tms.ecommerce.payment.repository;

import com.tms.ecommerce.payment.entity.Payment;
import com.tms.ecommerce.auth.entity.User;
import com.tms.ecommerce.order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByUser(User user);
    Optional<Payment> findByOrder(Order order);
}
