package com.ShopSphere.repository;

import com.ShopSphere.entity.Payment;

public interface PaymentService {

	Payment initiatePayment(Long orderId);

	Payment getPaymentById(Long paymentId);

	Payment getPaymentByOrderId(Long orderId);

	Payment updatePaymentStatus(Long paymentId, String status);
}
