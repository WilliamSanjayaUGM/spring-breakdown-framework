package com.learn.breakdown_spring.service;

import java.io.IOException;
import java.nio.file.Files;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

@Component
public class EmailService implements ApplicationContextAware{
	
	ApplicationContext applicationContext;
	
	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		this.applicationContext = applicationContext;
	}
	
	public void sendEmail(String to) {
		try {
			//1. Use context to load file dynamically
			Resource resource = applicationContext.getResource("classpath:templates/welcome.html");
			String content = new String(Files.readAllBytes(resource.getFile().toPath()));
			
			System.out.println("Mengirim email ke " + to + " dengan isi template...");
		}catch(IOException e) {
			// 2. Use Context to publish Event
			// Other component could 'listen' this event without EmailService knows them
			applicationContext.publishEvent(new EmailFailureEvent("Gagal baca template!"));
		}
	}
}
