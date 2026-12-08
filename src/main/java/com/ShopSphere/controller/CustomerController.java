package com.ShopSphere.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ShopSphere.entity.Product;
import com.ShopSphere.entity.User;
import com.ShopSphere.service.ProductService;
import com.ShopSphere.service.UserService;

@Controller
@RequestMapping("/customer")
public class CustomerController {

	private UserService userService;

	private ProductService productService;

	public CustomerController(UserService userService, ProductService productService) {
		this.userService = userService;
		this.productService = productService;
	}

	@GetMapping("/dashboard")
	public String customerDashboard(Model model) {

		return "customer-dashboard";
	}

	@GetMapping("/products")
	public String customerProducts(Model model) {

		List<Product> products = productService.getAllProducts();
		model.addAttribute("products",products);

		return "customer-products";
	}

	@GetMapping("/categories")
	public String customerCategories() {
		return "customer-categories";
	}

	@GetMapping("/logout")
	public String customerLogout() {
		return "logout";
	}

	@GetMapping("/profile")
	public String customerProfile(Principal principal, Model model) {

		String name = principal.getName();

		User user = userService.getUserByEmail(name);

		model.addAttribute("customer", user);

		return "customer-profile";
	}

	@GetMapping("/orders")
	public String customerOrders() {
		return "customer-orders";
	}

	@GetMapping("/cart")
	public String customerCart() {
		return "customer-cart";
	}

}
