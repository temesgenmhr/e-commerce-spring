package com.tms.ecommerce.order;

import com.tms.ecommerce.auth.entity.User;
import com.tms.ecommerce.order.dto.*;
import com.tms.ecommerce.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PreAuthorize("hasAuthority('ORDER_CREATE')")
    @PostMapping("/create")
    public ResponseEntity<OrderDTO> createOrder(Authentication authentication,
            @RequestBody CreateOrderRequest request) {
        User user = (User) authentication.getPrincipal();
        return ResponseEntity.ok(orderService.createOrder(user, request));
    }

    @PreAuthorize("hasAuthority('ORDER_READ')")
    @GetMapping("/{orderUuid}")
    public ResponseEntity<OrderDTO> getOrder(@PathVariable String orderUuid) {
        return ResponseEntity.ok(orderService.getOrderByUuid(orderUuid));
    }

    @PreAuthorize("hasAuthority('ORDER_STATUS_UPDATE')")
    @PutMapping("/update-status")
    public ResponseEntity<OrderDTO> updateOrderStatus(@RequestBody UpdateOrderStatusRequest request) {
        return ResponseEntity.ok(orderService.updateOrderStatus(request.getOrderUuid(), request.getStatus()));
    }

    @PreAuthorize("hasAuthority('ORDER_DELETE')")
    @DeleteMapping("/cancel/{orderUuid}")
    public ResponseEntity<Void> cancelOrder(@PathVariable String orderUuid) {
        orderService.cancelOrder(orderUuid);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasAuthority('ORDER_READ')")
    @GetMapping("/history")
    public ResponseEntity<List<OrderDTO>> getOrderHistory(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return ResponseEntity.ok(orderService.getOrderHistory(user));
    }
}
