package com.order.processing.service.serviceimpl;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.orderprocessing.event.Event;
import com.example.orderprocessing.event.OrderCancelledEvent;
import com.example.orderprocessing.event.OrderCreatedEvent;
import com.example.orderprocessing.event.PaymentReceivedEvent;
import com.example.orderprocessing.event.ShippingScheduledEvent;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class EventIngestionService {

	@Autowired
 ObjectMapper mapper ;
	@Autowired
	 EventProcessor eventProcessor;


	public void ingestEventsFromMultipart(MultipartFile file) throws IOException {
	    try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
	        String line;
	        while ((line = reader.readLine()) != null) {
	            JsonNode jsonNode = mapper.readTree(line);
	            String eventType = jsonNode.get("eventType").asText();

	            Event event = switch (eventType) {
	                case "OrderCreated" -> mapper.treeToValue(jsonNode, OrderCreatedEvent.class);
	                case "PaymentReceived" -> mapper.treeToValue(jsonNode, PaymentReceivedEvent.class);
	                case "ShippingScheduled" -> mapper.treeToValue(jsonNode, ShippingScheduledEvent.class);
	                case "OrderCancelled" -> mapper.treeToValue(jsonNode, OrderCancelledEvent.class);
	                default -> {
	                    System.out.println("Unknown eventType: " + eventType); // logging fallback
	                    yield null;
	                }
	            };

	            if (event != null) {
	                eventProcessor.processEvent(event);
	            }
	        }
	    }
	}


	

  
}
