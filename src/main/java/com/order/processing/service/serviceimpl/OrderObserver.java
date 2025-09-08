package com.order.processing.service.serviceimpl;

import com.example.orderprocessing.event.Event;
import com.order.processing.entity.Order;
import com.order.processing.entity.OrderStatus;

public interface OrderObserver {
	void onOrderStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus);

	void onEventProcessed(Event event, Order order);

}
