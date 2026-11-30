package com.ShopSphere.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ShopSphere.entity.Category;
import com.ShopSphere.entity.Product;
import com.ShopSphere.service.CategoryService;
import com.ShopSphere.service.ProductService;

@Controller
@RequestMapping("/customer")
public class CustomerController {

	@GetMapping("/dashboard")
	public String customerDashboard(Model model) {
		
		return "customer-dashboard";
	}

	@GetMapping("/products")
	public String customerProducts() {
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
	public String customerProfile() {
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
