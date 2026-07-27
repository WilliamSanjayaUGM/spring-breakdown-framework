package com.learn.breakdown_spring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.breakdown_spring.service.ShipmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/shipment")
@RequiredArgsConstructor
public class ShipmentController {
	
	private final ShipmentService shipmentService;
	
	@GetMapping("/test")
	public String printTest() {
		return shipmentService.printHelloTest();
	}
}
