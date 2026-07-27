package com.learn.breakdown_spring.aware;

import org.springframework.stereotype.Component;

@Component
public class ExportTask {
	private String data;
	
	public void setData(String data) {
		this.data = data;
	}
	
	public void run() {
		System.out.println("Memproses data: " + data + " pada instance Task: " + this.hashCode());
	}
}
