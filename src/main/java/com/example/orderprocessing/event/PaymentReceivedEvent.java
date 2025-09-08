package com.example.orderprocessing.event;

import java.time.Instant;
import java.time.LocalDate;

import lombok.Data;
@Data
public class PaymentReceivedEvent extends Event {
    private String orderId;
    private double amountPaid;
	
    
    
}


