package com.learn.breakdown_spring.proxy.jdklib;

public class NotificationServiceImpl implements NotificationService{

	@Override
	public void send(String message) {
		System.out.println("Sending message "+ message);
	}

}
