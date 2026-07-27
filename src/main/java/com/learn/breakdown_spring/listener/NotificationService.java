package com.learn.breakdown_spring.listener;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
	
	@EventListener
	public void handleShipmentCreated(ShipmentCreatedEvent event) {
		System.out.println("Kirim WhatsApp untuk pengiriman: " + event.getShipmentId());
	}
}
