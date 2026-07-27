package com.learn.breakdown_spring.listener;

public class ShipmentCreatedEvent {
	private String shipmentId;
	public ShipmentCreatedEvent(String shipmentId) { this.shipmentId = shipmentId; }
    public String getShipmentId() { return shipmentId; }
}
