package com.ShopSphere.repository;

import java.util.List;

import com.ShopSphere.entity.Order;

public interface OrderService {

	Order placeOrder(Long userId);

	Order getOrderById(Long orderId);

	List<Order> getOrdersByUserId(Long userId);

	Order updateOrderStatus(Long orderId, String status);

	void cancelOrder(Long orderId);
}
