package com.learn.breakdown_spring.listener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {
	
	@Autowired
	private ApplicationEventPublisher eventPublisher;
	
	public void createShipment(String id) {
		System.out.println("Membuat pengiriman: " + id);
		
		eventPublisher.publishEvent(new ShipmentCreatedEvent(id));
	}
}
