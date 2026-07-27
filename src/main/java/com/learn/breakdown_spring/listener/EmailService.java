package com.learn.breakdown_spring.listener;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
	
	@EventListener
	public void handleEmailSent(ShipmentCreatedEvent event) {
		System.out.println("Kirim email dengan Id: " + event.getShipmentId());
	}
}
