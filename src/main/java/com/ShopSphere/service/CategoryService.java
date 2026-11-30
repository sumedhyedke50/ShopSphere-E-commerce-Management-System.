package com.ShopSphere.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ShopSphere.entity.Category;
import com.ShopSphere.repository.CategoryRepository;

@Service
public class CategoryService {

	@Autowired
	private static CategoryRepository categoryRepository;

	private Category saveCategory(Category category) {
		return categoryRepository.save(category);
	}

	public static List<Category> getAllCategories() {
		return categoryRepository.findAll();

	}
}
