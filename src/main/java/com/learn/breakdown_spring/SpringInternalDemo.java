package com.learn.breakdown_spring;

import org.springframework.beans.factory.support.CglibSubclassingInstantiationStrategy;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.transaction.annotation.AnnotationTransactionAttributeSource;
import org.springframework.transaction.interceptor.TransactionAttribute;

import com.learn.breakdown_spring.service.ShipmentService;

//8. 
public class SpringInternalDemo {
	public static void main(String[] args) {
		//1. Initiate factory
		DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
		
		//2. Simulate Instantiation Strategy
		// Default, spring use cglib if there's method override
		factory.setInstantiationStrategy(new CglibSubclassingInstantiationStrategy());
		
		//3. Add BeanDefinition to BeanDefinitionMap
		RootBeanDefinition bd = new RootBeanDefinition(ShipmentService.class);
		factory.registerBeanDefinition("shipmentService", bd);
		
		// 4. Simulasi Pembacaan Atribut Transaksi
		AnnotationTransactionAttributeSource txSource = new AnnotationTransactionAttributeSource();
		try {
			TransactionAttribute attr = txSource.getTransactionAttribute(
					ShipmentService.class.getMethod("saveData"), ShipmentService.class);
			
			if(attr!=null) {
				System.out.println("Transaksi Terdeteksi! Isolasi: " + attr.getIsolationLevel());
			}
		}catch (NoSuchMethodException e) { e.printStackTrace(); }
		
		ShipmentService service = factory.getBean(ShipmentService.class);
		service.saveData();
	}
}
