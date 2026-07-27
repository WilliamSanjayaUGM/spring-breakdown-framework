package com.learn.breakdown_spring.proxy.jdklib;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class NotificationLogHandler implements InvocationHandler{
	private final Object target;
	public NotificationLogHandler(Object target) {
		this.target = target;
	}
	
	@Override
	public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
		System.out.println("[JDK Proxy] before send...");
		Object result = method.invoke(target, args);
		System.out.println("[JDK Proxy] after send...");
        return result;
	}

}
