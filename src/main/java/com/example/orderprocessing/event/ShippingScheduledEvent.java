package com.example.orderprocessing.event;

import java.time.LocalDate;

import lombok.Data;
@Data
public class ShippingScheduledEvent extends Event {
    private String orderId;
    private LocalDate shippingDate;
	
    
}


