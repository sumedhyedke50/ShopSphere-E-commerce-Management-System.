package com.ShopSphere.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ShopSphere.entity.Cart;
import com.ShopSphere.repository.CartRepository;
import com.ShopSphere.repository.CartService;

@Service
public class CartServiceImpl implements CartService {
	
	@Autowired
	 private final CartRepository cartRepository;

	
	
	    public CartServiceImpl(CartRepository cartRepository) {
	        this.cartRepository = cartRepository;
	    }

		@Override
		public Cart getCartByUserId(Long userId) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public Cart addProductToCart(Long userId, Long productId, Integer quantity) {
			
			return null;
		}

		@Override
		public Cart updateCartItem(Long cartItemId, Integer quantity) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public void removeCartItem(Long cartItemId) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void	 clearCart(Long userId) {
			// TODO Auto-generated method stub
			
		}

	  
}
