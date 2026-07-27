package com.learn.breakdown_spring.service;

import org.springframework.beans.factory.annotation.Autowired;

public class Car {
	
	@Autowired
	private Engine engine;
	
	public void drive() {
		System.out.println("Mobil berjalan dengan mesin: " + engine.getType());
	}
}
