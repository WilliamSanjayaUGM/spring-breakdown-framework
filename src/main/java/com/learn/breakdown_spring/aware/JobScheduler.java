package com.learn.breakdown_spring.aware;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.stereotype.Component;

@Component
public class JobScheduler implements BeanFactoryAware{
	
	private BeanFactory factory;

	@Override
	public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
		this.factory = beanFactory;
	}
	
	public void schedule(String payload) {
        // MENGAMBIL BEAN BARU SETIAP SAAT (Prototype)
        ExportTask task = factory.getBean(ExportTask.class);
        task.setData(payload);
        task.run();
    }
}
