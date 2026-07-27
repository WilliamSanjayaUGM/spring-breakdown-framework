package com.learn.breakdown_spring.interceptor;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

import com.learn.breakdown_spring.service.DatabaseConnectionManager;

@Component
public class CustomLifecycleInterceptor implements BeanPostProcessor{
	
	@Override
	public @Nullable Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
		if(bean instanceof DatabaseConnectionManager) {
			System.out.println(">>> BPP Before Init: Check safety for bean: " + beanName);
		}
		// We can return different Object (Proxy) here if we want
		return bean;
	}
	
	@Override
	public @Nullable Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
		if(bean instanceof DatabaseConnectionManager) {
			System.out.println(">>> BPP After Init: Bean " + beanName + " is fully ready!");
		}
		return bean;
	}
}
