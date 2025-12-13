package com.tms.ecommerce.order.service;

import com.tms.ecommerce.auth.entity.User;
import com.tms.ecommerce.order.dto.*;

import java.util.List;

public interface OrderService {
    OrderDTO createOrder(User user, CreateOrderRequest request);

    OrderDTO getOrderByUuid(String orderUuid);

    OrderDTO updateOrderStatus(String orderUuid, String status);

    void cancelOrder(String orderUuid);

    List<OrderDTO> getOrderHistory(User user);
}
