package com.order.processing.service.serviceimpl;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.example.orderprocessing.event.*;
import com.order.processing.entity.Order;
import com.order.processing.entity.OrderStatus;
@Component
public class LoggerObserver implements OrderObserver{
	 private static final Logger logger = LoggerFactory.getLogger(LoggerObserver.class);
	    
	    @Override
	    public void onOrderStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {

	        logger.info("Order {} status changed from {} to {}", 
	                   order.getOrderId(), oldStatus, newStatus);
	    }
	    
	    @Override
	    public void onEventProcessed(Event event, Order order) {
	        logger.info("Processed event {} for order {}: {}", 
	                   event.getEventId(), order.getOrderId(), event.getEventType());
	    }

}
