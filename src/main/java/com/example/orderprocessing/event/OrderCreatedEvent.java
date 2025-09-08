// OrderCreatedEvent.java
package com.example.orderprocessing.event;



import java.util.List;

import com.order.processing.entity.OrderItem;

import lombok.Data;
@Data
public class OrderCreatedEvent extends Event {
    private String orderId;
    private String customerId;
    private List<OrderItem> items;
    private double totalAmount;
	
    
}


