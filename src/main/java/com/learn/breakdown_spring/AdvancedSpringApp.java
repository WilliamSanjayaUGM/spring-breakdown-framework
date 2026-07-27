package com.learn.breakdown_spring;

import org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.learn.breakdown_spring.service.Car;
import com.learn.breakdown_spring.service.Engine;

//3. 99% modern way spring boot
public class AdvancedSpringApp {
	public static void main (String[] args) {
		//1. Context initialization , eager loading
		// Use AnnotationConfigApplicationContext to support annotation
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
		
		//2. Register bean explicitly using BeanDefinition
		context.registerBeanDefinition("engine", 
				BeanDefinitionBuilder.rootBeanDefinition(Engine.class).getBeanDefinition());
		
		context.registerBeanDefinition("car", 
				BeanDefinitionBuilder.rootBeanDefinition(Car.class).getBeanDefinition());
		
		/* 
        3. Manual Autowired Processor (Opsional dalam AnnotationConfigApplicationContext)
        Sebenarnya AnnotationConfigApplicationContext sudah menyertakan ini secara otomatis.
        Namun, jika Anda menggunakan context yang sangat dasar (GenericApplicationContext), 
        Anda harus mendaftarkannya agar @Autowired bisa bekerja:
     */
		context.registerBeanDefinition("autowiredProcessor", 
				BeanDefinitionBuilder.rootBeanDefinition(AutowiredAnnotationBeanPostProcessor.class).getBeanDefinition());
		
		// 4. REFRESH: Langkah krusial untuk memulai siklus hidup Spring
        // Di sini BeanPostProcessor diproses dan bean di-instansiasi
        context.refresh();
        
        //5. Use it
        Car myCar = context.getBean(Car.class);
        myCar.drive();
        
        context.close();
	}
}
