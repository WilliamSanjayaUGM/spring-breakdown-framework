package com.learn.breakdown_spring;

import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.context.annotation.ClassPathBeanDefinitionScanner;

import com.learn.breakdown_spring.service.ShipmentService;

//1. The old way, minimalist approach (when resource limited, use DefaultListableBeanFactory)
public class ManualScannerExample {
	public static void main(String[] args) {
		//1. Instansiasi BeanFactory (Factory), lazy load
		DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
		
		//2. Create scanner and connect it to Factory as registry
		//This scanner will automatically search for @Component, @Service, etc.
		ClassPathBeanDefinitionScanner scanner = new ClassPathBeanDefinitionScanner(factory);
		
		// 3. Jalankan pemindaian pada paket tertentu
        // Ini akan menghasilkan BeanDefinition dan langsung mendaftarkannya ke factory
		int beanCount = scanner.scan("com.learn.breakdown_spring.controller", "com.learn.breakdown_spring.service");
		
		System.out.println("Jumlah bean yang didaftarkan: " + beanCount);
		
		//4. Get created bean automatically
		ShipmentService shipmentService = factory.getBean(ShipmentService.class);
		shipmentService.printHelloTest();
	}
}
