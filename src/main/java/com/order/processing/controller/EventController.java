package com.order.processing.controller;

import com.example.orderprocessing.event.Event;
import com.order.processing.entity.Order;
import com.order.processing.service.serviceimpl.EventIngestionService;
import com.order.processing.service.serviceimpl.EventProcessor;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/orders")
public class EventController {

  

    @Autowired
    private EventProcessor processor;
    
    @Autowired
    EventIngestionService eventIngestionService;
  
    
    @PostMapping("/upload")
    public ResponseEntity<String> uploadEventFile(@RequestParam("file") MultipartFile file) {
        try {
        	eventIngestionService.ingestEventsFromMultipart(file);
            return ResponseEntity.ok("Events processed successfully.");
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Failed to process file: " + e.getMessage());
        }
 
}
}
