package com.learn.breakdown_spring.executor;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Worker {
	public void doWork() {
		System.out.println("Worker " + this.hashCode() + " is working...");
	}
}
