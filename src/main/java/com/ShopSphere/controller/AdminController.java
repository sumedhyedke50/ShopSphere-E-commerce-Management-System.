package com.ShopSphere.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ShopSphere.entity.Product;
import com.ShopSphere.service.ProductService;

@Controller
@RequestMapping("/admin")
public class AdminController {

	private ProductService service;

	public AdminController(ProductService service) {
		this.service = service;
	}

	@GetMapping("/dashboard")
	public String adminDashboard() {
		return "admin-dashboard";
	}

	@GetMapping("/category-management")
	public String adminCategory() {
		return "admin-category-management";
	}

	@GetMapping("/customer-management")
	public String adminCustomer() {
		return "admin-customer-management";
	}

	@GetMapping("/add-products")
	public String addNewProduct(Model model) {
		model.addAttribute("product", new Product());
		return "addproducts";
	}

	@GetMapping("/products-management")
	public String adminProducts(Model model) {
		model.addAttribute("totalProducts", service.countAllProducts());
		model.addAttribute("activeProducts", service.countAllProducts());
		model.addAttribute("lowStockProducts", 0);
		return "adminProductManage";
	}

}
