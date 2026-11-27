package com.ShopSphere.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ShopSphere.entity.Cart;

@Service
public interface CartService {

	Cart getCartByUserId(Long userId);

	Cart addProductToCart(Long userId, Long productId, Integer quantity);

	Cart updateCartItem(Long cartItemId, Integer quantity);

	void removeCartItem(Long cartItemId);

	void clearCart(Long userId);

}
