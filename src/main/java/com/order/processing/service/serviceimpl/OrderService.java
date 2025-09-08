package com.order.processing.service.serviceimpl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.order.processing.entity.Order;
import com.order.processing.repository.OrderRepository;

@Service
public class OrderService {
	
	
	  @Autowired
	  OrderRepository orderRepository;
	    
	    public void saveOrder(Order order) {
	    	order.setOrderId(UUID.randomUUID().toString()); 
	    	orderRepository.save(order);
	    }
	    
	    public Optional<Order> findOrderById(String orderId) {
	        return orderRepository.findById(orderId);
	    }
	    
	    public List<Order> getAllOrders() {
	        return orderRepository.findAll();
	    }


}
