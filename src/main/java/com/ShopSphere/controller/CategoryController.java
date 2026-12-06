package com.ShopSphere.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ShopSphere.entity.Category;
import com.ShopSphere.entity.Product;
import com.ShopSphere.service.CategoryService;

@Controller
@RequestMapping("/admin/categories")
public class CategoryController {

	private CategoryService categoryService;

	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}

	@GetMapping("/add")
	public String openAddCategoryPage(Model model) {
		model.addAttribute("category", new Category());
		return "addcategories";
	}

	@PostMapping("/save-category")
	public String saveCategory(@ModelAttribute Category category, Model model) {
		Category returnCategory = categoryService.saveCategory(category);
		if (returnCategory != null)
			model.addAttribute("success", "category save successfully..");
		else
			model.addAttribute("error", "category can't save.");
		return "addcategories";
	}

	@GetMapping("/search{keyword}")
	public String searchProductByName(@RequestParam String keyword, Model model) {
		List<Category> category = categoryService.findByCategoryNameContainingIgnoreCase(keyword);
		if (category.isEmpty())
			model.addAttribute("error", "category not avilable");
		else
			model.addAttribute("success", "category found..");
		model.addAttribute("categories", category);

		return "admin-category-management";
	}

	@GetMapping("/edit{id}")
	public String editCategory(@PathVariable Long id, Model model) {
		Category category = categoryService.getCategoryById(id);
		model.addAttribute("category", category);
		return "admin/category-edit";
	}

	@PostMapping("/update")
	public String updateCategory(@ModelAttribute Category category, Model model) {
		categoryService.updateCategory(category);

		model.addAttribute("updated", "category updated successfully");
		return "admin-category-management";
	}

	@PostMapping("/delete{id}")
	public String deleteCategory(@PathVariable Long id) {
		String result = categoryService.deleteCategory(id);
		return "admin-category-management";
	}
}
