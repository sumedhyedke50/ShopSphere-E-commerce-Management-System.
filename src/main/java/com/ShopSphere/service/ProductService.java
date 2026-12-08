package com.ShopSphere.service;

import java.awt.print.Pageable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.ShopSphere.entity.Category;
import com.ShopSphere.entity.Product;
import com.ShopSphere.repository.ProductRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ProductService {

	private static ProductRepository productRepository;
	private CategoryService categoryservice;

	public ProductService(ProductRepository productRepository, CategoryService categoryservice) {
		this.productRepository = productRepository;
		this.categoryservice = categoryservice;
	}

	public static Page<Product> getAllProducts(Pageable pageable) {
		return (Page<Product>) productRepository.findAll();
	}

	public long countAllProducts() {

		return productRepository.count();
	}

	public long avilableProducts() {
		return productRepository.count();

	}

	public List<Product> ProductByProductId(long id) {
		return productRepository.findProductByProductId(id);
	}

	public List<Product> findByProductNameContainingIgnoreCase(String name) {

		return productRepository.findByProductNameContainingIgnoreCase(name);
	}

	public Product saveProduct(Product product) {
		List<Product> list = productRepository.findProductByProductId(1);

//		Category category = categoryservice.getCategoryByCategoryName(product.getCategoryName());
//		product.setCategory(category);
		product.setProductStatus(true);

		return productRepository.save(product);
	}

	public void deleteProductById(Long id) {

		productRepository.deleteById(id);

	}

	public Product getProductById(Long id) {
		Product product = productRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("no such type of product avilable"));
		return product;
	}

	public Product updateProduct(Product product) {

		return productRepository.save(product);
	}

	public List<Product> getAllProducts() {
		return productRepository.findAll();

	}

}
