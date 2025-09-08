package com.order.processing.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.*;

@Entity
@Table(name="orders")
@Data
public class Order {

   

  

	@Id
 
    private String orderId;
    private String customerId;
    private double totalAmount;
    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

    

    @OneToMany(mappedBy = "order",cascade = CascadeType.ALL)
    
    private List<OrderItem> items = new ArrayList<>();

	@OneToMany(mappedBy = "order")
	private List<OrderEvent> eventHistory=new ArrayList<>();

	

	

	
   
}
