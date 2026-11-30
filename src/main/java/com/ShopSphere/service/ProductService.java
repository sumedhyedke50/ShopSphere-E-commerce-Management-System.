package com.ShopSphere.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ShopSphere.entity.Product;
import com.ShopSphere.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private static ProductRepository productRepository;

	public static List<Product> getAllProducts() {

		return productRepository.findAll();

	}

	public long countAllProducts() {
		
		return productRepository.count();
	}

	public long avilableProducts() {
		return productRepository.count();
		
	}

	public Product findProductByProductId(long id) {
		return productRepository.findProductByProductId(id);
	}



}
