package com.order.processing.service.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.orderprocessing.event.Event;
import com.example.orderprocessing.event.OrderCreatedEvent;
import com.example.orderprocessing.event.PaymentReceivedEvent;
import com.order.processing.entity.Order;
import com.order.processing.entity.OrderStatus;

@Service
public class EventProcessor {

	@Autowired
 OrderService orderService;
	private final List<OrderObserver> observers;

	public EventProcessor(OrderService orderService, List<OrderObserver> observers) {
	    this.orderService = orderService;
	    this.observers = observers;
	}

	public void processEvent(Event event) {
	    if (event instanceof OrderCreatedEvent created) {
	        Order order = new Order();
	        order.setCustomerId(created.getCustomerId());
	        order.setOrderStatus(OrderStatus.PENDING);
	        order.setTotalAmount(created.getTotalAmount());
	        // Map items to OrderItem entities

	        orderService.saveOrder(order);

	        notifyObserversOnEvent(event, order);
	    }
	    else if (event instanceof PaymentReceivedEvent payment) {
	        Optional<Order> optionalOrder = orderService.findOrderById(payment.getOrderId());
	        if (optionalOrder.isPresent()) {
	            Order order = optionalOrder.get();
	            OrderStatus oldStatus = order.getOrderStatus();

	            if (payment.getAmountPaid() >= order.getTotalAmount()) {
	                order.setOrderStatus(OrderStatus.PAID);
	            } else {
	                order.setOrderStatus(OrderStatus.PARTIALLY_PAID);
	            }

	            orderService.saveOrder(order);
	            notifyObserversOnStatusChange(order, oldStatus, order.getOrderStatus());
	            notifyObserversOnEvent(event, order);
	        }
	    }
	    // Handle ShippingScheduledEvent and OrderCancelledEvent similarly
	}

	private void notifyObserversOnEvent(Event event, Order order) {
	    for (OrderObserver observer : observers) {
	        observer.onEventProcessed(event, order);
	    }
	}

	private void notifyObserversOnStatusChange(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
	    for (OrderObserver observer : observers) {
	        observer.onOrderStatusChanged(order, oldStatus, newStatus);
	    }
	}

}
