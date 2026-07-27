package com.learn.breakdown_spring.proxy.cglib;

import java.lang.reflect.Method;

import org.springframework.cglib.proxy.MethodInterceptor;
import org.springframework.cglib.proxy.MethodProxy;

public class CglibInterceptor implements MethodInterceptor{

	@Override
	public Object intercept(Object obj, Method method, Object[] args, MethodProxy proxy) throws Throwable {
		System.out.println("[CGLIB] before metode...");
        Object result = proxy.invokeSuper(obj, args); // Memanggil method subclass
        System.out.println("[CGLIB] Setelah metode...");
        return result;
	}

}
