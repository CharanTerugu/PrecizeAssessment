package com.example.orderprocessing.event;

import java.time.LocalDate;

import lombok.Data;
@Data
public class OrderCancelledEvent extends Event {
    private String orderId;
    private String reason;

}
