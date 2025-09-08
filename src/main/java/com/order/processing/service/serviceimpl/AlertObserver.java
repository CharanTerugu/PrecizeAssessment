package com.order.processing.service.serviceimpl;

import org.springframework.stereotype.Component;

import com.example.orderprocessing.event.Event;
import com.order.processing.entity.Order;
import com.order.processing.entity.OrderStatus;
@Component
public class AlertObserver implements OrderObserver{

	 @Override
	    public void onOrderStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
	        // Send alerts for critical status changes
	        if (isCriticalStatusChange(oldStatus, newStatus)) {
	            System.out.printf("ALERT: Order %s - Status changed to %s%n", 
	                            order.getOrderId(), newStatus);
	        }
	    }
	    
	    @Override
	    public void onEventProcessed(Event event, Order order) {
	        // Could send alerts for specific event types if needed
	        if ("OrderCancelled".equals(event.getEventType())) {
	            System.out.printf("ALERT: Order %s has been cancelled%n", order.getOrderId());
	        }
	    }
	    
	    private boolean isCriticalStatusChange(OrderStatus oldStatus, OrderStatus newStatus) {
	        return newStatus == OrderStatus.CANCELLED || 
	               newStatus == OrderStatus.SHIPPED ||
	               (oldStatus == OrderStatus.PENDING && newStatus == OrderStatus.PAID);
	    }

}
