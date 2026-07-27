package com.learn.breakdown_spring;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.learn.breakdown_spring.service.DatabaseConnectionManager;

// 7.
public class LifeCycleApp {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(LifeCycleApp.class);
		
		DatabaseConnectionManager manager = context.getBean(DatabaseConnectionManager.class);
		manager.executeQuery();
		
		// To trigger destroy
		context.close();
	}
}
