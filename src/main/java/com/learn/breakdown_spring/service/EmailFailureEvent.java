package com.learn.breakdown_spring.service;

public class EmailFailureEvent {
	private String message;
    public EmailFailureEvent(String message) { this.message = message; }
    public String getMessage() { return message; }
}
