package com.learn.breakdown_spring;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;

import com.learn.breakdown_spring.service.ReportService;

//2.  The old way, minimalist approach (when resource limited, use DefaultListableBeanFactory)
public class ExplicitBeanApp {
	
	public static void main(String[] args) {
		//1. Initiate Bean Factory, lazy load
		DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
		
		BeanDefinition reportServiceDef = BeanDefinitionBuilder
				.rootBeanDefinition(ReportService.class)
				.addPropertyValue("format", "PDF")
				.setScope(BeanDefinition.SCOPE_SINGLETON)
				.getBeanDefinition();
		
		factory.registerBeanDefinition("reportService", reportServiceDef);
		
		ReportService service = factory.getBean("reportService",ReportService.class);
		service.generate();
	}
}
