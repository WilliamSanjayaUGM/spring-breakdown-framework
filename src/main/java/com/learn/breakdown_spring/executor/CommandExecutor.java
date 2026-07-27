package com.learn.breakdown_spring.executor;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.stereotype.Component;

@Component
public class CommandExecutor implements BeanNameAware, BeanFactoryAware{
	private String beanName;
	private BeanFactory beanFactory;
	
	// Automatically filled by Spring before method initiation
	@Override
	public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
		this.beanFactory = beanFactory;
	}
	
	// Automatically filled by Spring before method initiation
	@Override
	public void setBeanName(String name) {
		this.beanName = name;
	}
	
	public void executeTask() {
		System.out.println("Executing task using bean: " + beanName);
		
		// Use Case: Mengambil bean Prototype secara dinamis agar selalu baru
        Worker worker = beanFactory.getBean(Worker.class);
        worker.doWork();
	}
}
