package com.learn.breakdown_spring.aware;

import org.springframework.beans.factory.BeanNameAware;
import org.springframework.stereotype.Component;

@Component
public class ConnectionMonitor implements BeanNameAware{
	private String dbIdentity;
	
	@Override
	public void setBeanName(String name) {
		// Spring automatically call this and give Id bean
		this.dbIdentity=name;
	}
	
	public void reportStatus() {
		System.out.println("[MONITOR SYSTEM] Status check untuk database: \" + dbIdentity");
	}
}
