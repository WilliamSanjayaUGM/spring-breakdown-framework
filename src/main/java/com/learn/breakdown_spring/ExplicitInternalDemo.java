package com.learn.breakdown_spring;

import java.lang.reflect.Field;
import java.util.Map;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.support.RootBeanDefinition;

import com.learn.breakdown_spring.service.ShipmentService;

//9.
public class ExplicitInternalDemo {
	public static void main(String[] args) throws Exception {
		// 1. DefaultListableBeanFactory ADALAH implementasi dari AbstractAutowireCapableBeanFactory
		DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
		
		// 2. Akses EKSPLISIT ke beanDefinitionMap (Menggunakan Refleksi karena Map ini 'protected')
		Field mapField = DefaultListableBeanFactory.class.getSuperclass() 	// DefaultListableBeanFactory
				.getSuperclass()	// AbstractAutowireCapableBeanFactory
				.getSuperclass()	// AbstractBeanFactory
				.getDeclaredField("beanDefinitionMap");
		mapField.setAccessible(true);
		Map<String, BeanDefinition> internalMap = (Map<String, BeanDefinition>) mapField.get(factory);
		
		// 3. Daftarkan BeanDefinition secara manual
		RootBeanDefinition bd = new RootBeanDefinition(ShipmentService.class);
		factory.registerBeanDefinition("manualBean", bd);
		
		// LIHAT: Sekarang map internal berisi definisi yang kita buat
        System.out.println("Apakah 'manualBean' ada di map internal? " + internalMap.containsKey("manualBean"));
        
        // 4. Penggunaan AbstractAutowireCapableBeanFactory untuk 'createBean'
        // Ini adalah method yang benar-benar mengubah "resep" (Definition) menjadi "objek" (Instance)
        // Method ini melakukan: Instantiation -> Populate Properties -> Initialize
        ShipmentService instance = (ShipmentService) factory.createBean(ShipmentService.class);
        
        instance.printHelloTest();
	}
}
