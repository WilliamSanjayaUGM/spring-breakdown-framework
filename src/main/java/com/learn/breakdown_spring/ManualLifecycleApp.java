package com.learn.breakdown_spring;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.learn.breakdown_spring.service.ShipmentService;

//4. 99% modern way spring boot
public class ManualLifecycleApp {
	
	public static void main(String[] args) {
		//1. Inisialisasi: use specific implementation
		ConfigurableApplicationContext context = new AnnotationConfigApplicationContext();
		
		//2. Bean registration (cast to specific type, or use register)
		((AnnotationConfigApplicationContext) context).register(ShipmentService.class);
		
		context.refresh();
		
		// check is it active ?
        System.out.println("Apakah konteks aktif? " + context.isActive());
        context.getEnvironment().setActiveProfiles("development");
        
        // register shutdown hook: ConfigurableApplicationContext feature
        context.registerShutdownHook();
        
        context.close();
	}
}
