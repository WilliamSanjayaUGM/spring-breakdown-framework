package com.learn.breakdown_spring.instantiationstrategy;

import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class StrategyInstantiationDemo {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
		
		// Take Beanfactory internal
		DefaultListableBeanFactory beanFactory = (DefaultListableBeanFactory)context.getBeanFactory();
		
		// add custom strategy
		beanFactory.setInstantiationStrategy(new CustomInstatiationStrategy());
		
		//Register bean
		context.registerBean("testBean", String.class, () -> "Hello World");
		context.refresh();
		
		System.out.println("Hasil: " + context.getBean("testBean"));
	}
}
