package com.learn.breakdown_spring.instantiationstrategy;

import java.lang.reflect.Constructor;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.beans.factory.support.SimpleInstantiationStrategy;

public class CustomInstatiationStrategy extends SimpleInstantiationStrategy{
	
	@Override
	public Object instantiate(RootBeanDefinition bd, @Nullable String beanName, BeanFactory owner) {
		System.out.println("Membuat bean: " + beanName + " menggunakan strategi kustom!");
        return super.instantiate(bd, beanName, owner);
	}
	
	@Override
	public Object instantiate(RootBeanDefinition bd, @Nullable String beanName, BeanFactory owner, Constructor<?> ctor,
			Object... args) {
		System.out.println("Membuat bean (dengan argumen): " + beanName);
        return super.instantiate(bd, beanName, owner, ctor, args);
	}
}
