package com.learn.breakdown_spring.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AsyncEmailService {
	
	@Async("taskExecutor")
	public void sendNotification() {
		System.out.println("Mengirim email di thread: " + Thread.currentThread().getName());
	}
}
