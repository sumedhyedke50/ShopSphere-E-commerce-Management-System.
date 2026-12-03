package com.ShopSphere.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ShopSphere.entity.Category;
import org.springframework.data.jpa.repository.Query;

public interface CategoryRepository extends JpaRepository<Category, Long>{

	@Query("SELECT c FROM Category c WHERE c.categoryName = :categoryName")
	Category findByCategoryName(String categoryName);

    boolean existsByCategoryName(String categoryName);

	List<Category> findByCategoryNameContainingIgnoreCase(String keyword);
	

}
