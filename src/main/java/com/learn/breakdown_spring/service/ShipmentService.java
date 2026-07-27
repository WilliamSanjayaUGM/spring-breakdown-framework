package com.learn.breakdown_spring.service;

import com.learn.breakdown_spring.annotations.ServiceTest;

import jakarta.transaction.Transactional;

@ServiceTest
public class ShipmentService {
	
	public String printHelloTest() {
		return "Hello Test";
	}
	
	@Transactional
	public void saveData() {
		System.out.println("Menyimpan data ke database...");
	}
}