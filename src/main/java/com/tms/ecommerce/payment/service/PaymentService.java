package com.tms.ecommerce.payment.service;

import com.tms.ecommerce.payment.dto.PaymentRequest;
import com.tms.ecommerce.payment.dto.PaymentResponse;
import com.tms.ecommerce.auth.entity.User;

public interface PaymentService {
    PaymentResponse initiatePayment(User user, PaymentRequest request);
    PaymentResponse getPaymentByOrder(Long orderId);
    PaymentResponse getLatestPaymentForUser(User user);
}
