package com.ShopSphere.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "payments")
public class Payment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long paymentId;

	@OneToOne
	@JoinColumn(name = "order_id", nullable = false, unique = true)
	private Order order;

	private BigDecimal amount;

	@Enumerated(EnumType.STRING)
	private PaymentStatus paymentStatus;

	private String paymentMethod;

	private String transactionId;

	private LocalDateTime paymentDate;
}
