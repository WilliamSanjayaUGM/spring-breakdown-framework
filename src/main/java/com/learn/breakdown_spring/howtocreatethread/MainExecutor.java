package com.learn.breakdown_spring.howtocreatethread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainExecutor {
	public static void main(String[] args) {
		// 1. Create thread pool
		ExecutorService executor = Executors.newFixedThreadPool(5);
//		ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();
		
		// 2. Assign task to executor
		for(int i=1;i <=5; i++) {
			int taskId = i;
			executor.execute(() -> {
				System.out.println("Tugas " + taskId + " dijalankan oleh: " + Thread.currentThread().getName());
			});
		}
		
		// 3. shutdown executor after finish
		executor.shutdown();
	}
}
