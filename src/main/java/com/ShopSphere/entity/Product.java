package com.ShopSphere.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long productId;

	@Column(nullable = false)
	@NotBlank(message = "product name is required")
	private String productName;

	private String productDescription;

	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal price;

	private int stockQuantity;

	@ManyToOne
	@JoinColumn(name = "categoryId")
	private Category category;

	@Transient
	private String categoryName;

	@Column
	private boolean productStatus;


	@OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
	private ProductImage productImages;
}