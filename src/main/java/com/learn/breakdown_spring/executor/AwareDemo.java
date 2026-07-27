package com.learn.breakdown_spring.executor;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AwareDemo {
	
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();
		ctx.scan("com.learn.breakdown_spring.executor");
		ctx.refresh();
		
		CommandExecutor executor = ctx.getBean(CommandExecutor.class);
		executor.executeTask();
		executor.executeTask();	// Worker akan punya hashcode berbeda karena prototype
	}
}
