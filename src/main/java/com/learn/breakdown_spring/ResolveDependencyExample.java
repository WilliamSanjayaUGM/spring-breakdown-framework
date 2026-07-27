package com.learn.breakdown_spring;

import java.lang.reflect.Field;

import org.springframework.beans.factory.config.DependencyDescriptor;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;

import com.learn.breakdown_spring.service.Car;
import com.learn.breakdown_spring.service.Engine;

//6.
public class ResolveDependencyExample {
	
	public static void main(String[] args) throws Exception {
		DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
		
		//1. Register bean to factory
		factory.registerSingleton("engineV8", new Engine("V8 Turbo"));
		
		//2. Car need engine (cause the Autowire)
		Car myCar = new Car();
		
		// 3. Ambil refleksi Field yang memiliki @Autowired
		Field field = Car.class.getDeclaredField("engine");
		
		// 4. Bungkus field tersebut ke dalam DependencyDescriptor
        // Parameter 'true' berarti dependensi ini wajib (required = true)
		DependencyDescriptor descriptor = new DependencyDescriptor(field, true);
		
		// 5. EKSEKUSI: resolveDependency()
        // Spring akan mencari bean yang cocok berdasarkan tipe Engine
		Object resolvedEngine = factory.resolveDependency(descriptor, null);
		
		// 6. Set that "engine" field become accesible
		field.setAccessible(true);
		
		// 7. set Car with required dependency (resolvedEngine)
		field.set(myCar, resolvedEngine);
		
		myCar.drive();
	}
}
