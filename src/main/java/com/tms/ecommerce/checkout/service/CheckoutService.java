package com.tms.ecommerce.checkout.service;

import com.tms.ecommerce.checkout.dto.CheckoutDTO;
import com.tms.ecommerce.auth.entity.User;
import com.tms.ecommerce.order.entity.Order;

public interface CheckoutService {
    CheckoutDTO checkout(User user, Order order, String paymentMethod);
    CheckoutDTO getCheckoutByOrder(Order order);
    CheckoutDTO getLatestCheckoutForUser(User user);
}
