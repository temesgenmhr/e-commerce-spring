package com.tms.ecommerce.order.service;

import com.tms.ecommerce.auth.entity.User;
import com.tms.ecommerce.order.dto.*;

public interface OrderService {
    OrderDTO createOrder(User user, CreateOrderRequest request);
    OrderDTO getOrderByUuid(String orderUuid);
    OrderDTO updateOrderStatus(String orderUuid, String status);
    void cancelOrder(String orderUuid);
    OrderDTO getOrderHistory(User user);
}
