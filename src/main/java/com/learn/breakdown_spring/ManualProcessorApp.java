package com.learn.breakdown_spring;

import org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.context.annotation.CommonAnnotationBeanPostProcessor;
import org.springframework.context.annotation.ConfigurationClassPostProcessor;
import org.springframework.context.support.GenericApplicationContext;

import com.learn.breakdown_spring.config.AppConfig;
import com.learn.breakdown_spring.service.ShipmentService;

//5. If using AnnotationConfigApplicationContext, not need to register all these manually, spring will automaically call AnnotationConfigUtils.registerAnnotationConfigProcessors()
public class ManualProcessorApp {
	public static void main(String[] args) {
		GenericApplicationContext context = new GenericApplicationContext();
		
		//1. ConfigurationClassPostProcessor
		// Processing @Configuration, @Import, and @Bean
		context.registerBeanDefinition("configProcessor", 
				BeanDefinitionBuilder.rootBeanDefinition(ConfigurationClassPostProcessor.class).getBeanDefinition());
		
		//2. AutowiredAnnotationBeanPostProcessor
		// Processing @Autowired, @Value, and @Inject
		context.registerBeanDefinition("autowiredProcessor", 
				BeanDefinitionBuilder.rootBeanDefinition(AutowiredAnnotationBeanPostProcessor.class).getBeanDefinition());
		
		//3. CommonAnnotationBeanPostProcessor
		// Handle annotation standard JSR-250, ex: @PostConstruct, @PreDestroy
		context.registerBeanDefinition("commonProcessor", 
				BeanDefinitionBuilder.rootBeanDefinition(CommonAnnotationBeanPostProcessor.class).getBeanDefinition());
		
		context.registerBean(AppConfig.class);
		
		context.refresh();
		ShipmentService service = context.getBean(ShipmentService.class);
		service.printHelloTest();
		context.close();
	}
}
