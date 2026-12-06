package com.ShopSphere.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ShopSphere.entity.Category;
import com.ShopSphere.repository.CategoryRepository;

@Service
public class CategoryService {

	private static CategoryRepository categoryRepository;

	public CategoryService(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}

	public Category saveCategory(Category category) {
		return categoryRepository.save(category);
	}

	public static List<Category> getAllCategories() {
		return categoryRepository.findAll();

	}

	public Category getCategoryByCategoryName(String categoryName) {
		return categoryRepository.findByCategoryName(categoryName);

	}

	public List<Category> findByCategoryNameContainingIgnoreCase(String keyword) {

		return categoryRepository.findByCategoryNameContainingIgnoreCase(keyword);
	}

	public Category updateCategory(Category category) {
		return categoryRepository.save(category);

	}

	public String deleteCategory(Long id) {
		categoryRepository.deleteById(id);
		return "Category Deleted";
	}

	public Category getCategoryById(Long id) {
		Category category = categoryRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));
		return category;
	}

}
