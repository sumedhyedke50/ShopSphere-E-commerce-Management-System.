package com.ShopSphere.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ShopSphere.entity.Product;
import com.ShopSphere.service.ProductService;

@Controller
@RequestMapping("/admin")
public class AdminController {

	@GetMapping("/dashboard")
	public String adminDashboard() {
		return "admin-dashboard";
	}
	
	@GetMapping("/add-new-product")
	public String addNewProduct(Model model)
	{
		model.addAttribute("product",new Product());
		return "addproducts";
	}
	
	@Autowired
	ProductService service;

	@GetMapping("/products")
	public String openProducts(Model model) {

		List<Product> products = service.getAllProducts();
		long totalCount = service.countAllProducts();
		long avilableProducts = service.avilableProducts();
		System.err.println(products);
		model.addAttribute("products",products);
		model.addAttribute("availableProducts",avilableProducts);
		model.addAttribute("totalProducts",totalCount);
		model.addAttribute("outOfStockProducts",5);
		return "products";
	}
	
	@GetMapping("/products/{id}")
	public String searchProduct(@PathVariable long id)
	{
		System.err.println(id);
		Product product= service.findProductByProductId(id);
		System.err.println(product.getProductName());
		System.err.println(product.getProductId());
		return "editpage";
	}
	

	
	@GetMapping("/products-management")
	public String adminProducts()
	{
		return "admin-product-management";
	}
	
	@GetMapping("/category-management")
	public String adminCategory()
	{
		return "admin-category-management";
	}
	
	@GetMapping("/customer-management")
	public String adminCustomer()
	{
		return "admin-customer-management";
	}
}
