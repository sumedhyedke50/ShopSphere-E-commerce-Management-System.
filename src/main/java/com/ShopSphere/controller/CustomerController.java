package com.ShopSphere.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CustomerController {

	@GetMapping("/customer/dashboard")
    public String customerDashboard() {
        return "customer-dashboard";
    }
	
	@GetMapping("/customer/products")
    public String customerProducts() {
        return "customer-products";
    }
	
	@GetMapping("/customer/categories")
    public String customerCategories() {
        return "customer-categories";
    }
	
	@GetMapping("/customer/logout")
    public String customerLogout() {
        return "logout";
    }
}
