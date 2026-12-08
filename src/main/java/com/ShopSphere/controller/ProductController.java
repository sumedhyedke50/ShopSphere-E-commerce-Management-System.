package com.ShopSphere.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ShopSphere.entity.Product;
import com.ShopSphere.service.ProductService;

@Controller
@RequestMapping("/admin")
public class ProductController {

	private ProductService service;

	public ProductController(ProductService service) {
		this.service = service;
	}

	@GetMapping("/search-products")
	public String openProducts(Model model) {

		List<Product> products = service.getAllProducts();
		long totalCount = service.countAllProducts();
		long avilableProducts = service.avilableProducts();
		System.err.println(products);
		model.addAttribute("products", products);
		model.addAttribute("availableProducts", avilableProducts);
		model.addAttribute("totalProducts", totalCount);
		model.addAttribute("outOfStockProducts", 5);
		return "products";
	}

	@GetMapping("/products")
	public String searchProduct(@RequestParam String keyword, Model model) {
		List<Product> productList;

		if (keyword != null && !keyword.isBlank()) {

			productList = service.findByProductNameContainingIgnoreCase(keyword);

			if (!productList.isEmpty()) {
				model.addAttribute("successMessage", "Products found!");
			} else {
				model.addAttribute("errorMessage", "No products found!");
			}

		} else {

			productList = service.getAllProducts();
		}

		model.addAttribute("products", productList);
		model.addAttribute("totalProducts", service.countAllProducts());
		model.addAttribute("activeProducts", service.countAllProducts());
		model.addAttribute("lowStockProducts", 0);

		return "adminProductManage";
	}

	@PostMapping("/save-product")
	public String saveProduct(@ModelAttribute Product product, Model model) {

		Product prod = service.saveProduct(product);

		if (prod != null) {
			model.addAttribute("success", "product saved successfully..");
		} else {
			model.addAttribute("error", "product can't saved ..");
		}

		return "addproducts";
	}

	@PostMapping("/deleteproduct{id}")
	public String deleteProduct(@PathVariable Long id, Model model) {
		model.addAttribute("totalProducts", service.countAllProducts());
		model.addAttribute("activeProducts", service.countAllProducts());
		model.addAttribute("lowStockProducts", 0);
		service.deleteProductById(id);
		model.addAttribute("delete", "product deleted..");
		return "adminProductManage";
	}

	@GetMapping("/products/edit/{id}")
	public String editProduct(@PathVariable Long id, Model model) {
		Product product = service.getProductById(id);
		model.addAttribute("product", product);
		return "admin/product-edit";
	}

	@PostMapping("/products/update")
	public String updateProduct(@ModelAttribute Product product, Model model) {

		service.updateProduct(product);
		model.addAttribute("update", "product updated successfulyy..");
		return "adminProductManage";
	}

}
