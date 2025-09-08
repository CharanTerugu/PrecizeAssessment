package com.example.orderprocessing.event;


import java.time.LocalDate;



public abstract class Event {
    private String eventId;
    private LocalDate timestamp;
    private String eventType;
    
    public Event() {
    	super();
    }
	public Event(String eventId, LocalDate timestamp, String eventType) {
		super();
		this.eventId = eventId;
		this.timestamp = timestamp;
		this.eventType = eventType;
	}
	public String getEventId() {
		return eventId;
	}
	public void setEventId(String eventId) {
		this.eventId = eventId;
	}
	public LocalDate getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(LocalDate timestamp) {
		this.timestamp = timestamp;
	}
	public String getEventType() {
		return eventType;
	}
	public void setEventType(String eventType) {
		this.eventType = eventType;
	}
	
    
    
   
}
