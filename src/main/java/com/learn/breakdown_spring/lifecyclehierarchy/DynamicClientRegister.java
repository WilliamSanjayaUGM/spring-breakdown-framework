package com.learn.breakdown_spring.lifecyclehierarchy;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.RuntimeBeanReference;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.stereotype.Component;

import com.learn.breakdown_spring.lifecyclehierarchy.exampleclass.CifSoapClient;

/**
 * Runs before BeanFactoryPostProcessor
 * Use for: Register new bean definitions dynamically, scan external configs, create beans programmatically
 * Real usecase: Feign clients, Kafka listeners, Spring Data repositories, all dynamically registered like this
 */
@Component
public class DynamicClientRegister implements BeanDefinitionRegistryPostProcessor{

	@Override
	public void postProcessBeanDefinitionRegistry(BeanDefinitionRegistry registry) throws BeansException {
		RootBeanDefinition def = new RootBeanDefinition(CifSoapClient.class);
		def.getConstructorArgumentValues().addIndexedArgumentValue(0, new RuntimeBeanReference("webServiceTemplate"));
		
		registry.registerBeanDefinition("cifSoapClient", def);
	}

}
