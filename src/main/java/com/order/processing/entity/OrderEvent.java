package com.order.processing.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;


@Entity
@Data
public class OrderEvent {
	
	@Id
	@GeneratedValue
	private Long id;
	private String description;
	private LocalDate timeStamp;
	@ManyToOne
	@JoinColumn(name="order_id")
	private Order order;

}
