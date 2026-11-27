package com.ShopSphere.service;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ShopSphere.entity.Cart;
import com.ShopSphere.entity.CartItem;
import com.ShopSphere.entity.Product;
import com.ShopSphere.entity.User;
import com.ShopSphere.repository.CartItemRepository;
import com.ShopSphere.repository.CartRepository;
import com.ShopSphere.repository.ProductRepository;
import com.ShopSphere.repository.UserRepository;

@Service
@Transactional
public class CartServiceImpl implements CartService {

	private final CartRepository cartRepository;
	private final CartItemRepository cartItemRepository;
	private final ProductRepository productRepository;
	private final UserRepository userRepository;

	public CartServiceImpl(CartRepository cartRepository, ProductRepository productRepository,
			CartItemRepository cartItemRepository, UserRepository userRepository) {

		this.cartItemRepository = cartItemRepository;
		this.cartRepository = cartRepository;
		this.productRepository = productRepository;
		this.userRepository = userRepository;
	}

	@Override
	public Cart getCartByUserId(Long userId) {

		User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

		return cartRepository.findByUserUserId(userId).orElseGet(() -> {

			Cart cart = new Cart();
			cart.setUser(user);

			return cartRepository.save(cart);
		});
	}

	@Override
	public Cart addProductToCart(Long userId, Long productId, Integer quantity) {

		if (quantity == null || quantity <= 0) {
			throw new RuntimeException("Quantity must be greater than zero");
		}

		User user = userRepository.findById(userId)
				.orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

		Product product = productRepository.findById(productId)
				.orElseThrow(() -> new RuntimeException("Product not found with ID: " + productId));

		if (product.getStockQuantity() < quantity) {
			throw new RuntimeException("Insufficient product stock");
		}

		
		  Cart cart = cartRepository.findByUserUserId(userId)
		            .orElseGet(() -> {
		                Cart newCart = new Cart();
		                newCart.setUser(user);
		                return cartRepository.save(newCart);
		            });
		  
		  CartItem cartItem = cartItemRepository
		            .findByCartCartIdAndProductProductId(
		                    cart.getCartId(), productId)
		            .orElse(null);
		  
		  if (cartItem != null) {

		        // 7. Update existing product quantity
		        int updatedQuantity = cartItem.getQuantity() + quantity;

		        if (updatedQuantity > product.getStockQuantity()) {
		            throw new RuntimeException("Requested quantity exceeds available stock");
		        }

		        cartItem.setQuantity(updatedQuantity);

		    } else {

		        // 8. Create new cart item
		        cartItem = new CartItem();
		        cartItem.setCart(cart);
		        cartItem.setProduct(product);
		        cartItem.setQuantity(quantity);
		        cartItem.setPrice(product.getPrice());

		        cart.getCartItems().add(cartItem);
		    }
		  cartItemRepository.save(cartItem);

		    // 11. Save cart
		    return cartRepository.save(cart);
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
	public void clearCart(Long userId) {
		// TODO Auto-generated method stub
		
	}

}
