package com.learn.breakdown_spring.service;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

// Show how the lifecycle is working
@Component
public class DatabaseConnectionManager implements InitializingBean, DisposableBean{
	private String connectionString;
	
	public DatabaseConnectionManager() {
		System.out.println("1. Constructor Bean is creating");
	}
	
	@PostConstruct
	public void initAnnotation() {
		System.out.println("2. @PostConstruct: is preparing the data");
	}
	
	//using interface initializingBean
	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("3. InitializingBean (afterPropertiesSet): Open Connection to Database");
		this.connectionString = "jdbc:mysql://localhost:3306/mydb";
	}
	
	public void executeQuery() {
        System.out.println("4. Logic: execute query using " + connectionString);
    }
	
	@PreDestroy
	public void cleanupAnnotation() {
        System.out.println("5. @PreDestroy: closing log file.");
    }
	
	@Override
	public void destroy() throws Exception {
		System.out.println("6. DisposableBean (destroy): Closing DB connection safely.");
	}

}
