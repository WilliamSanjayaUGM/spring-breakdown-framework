package com.learn.breakdown_spring.howtocreatethread;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MainMyCallable {
	public static void main(String[] args) {
//		ExecutorService executor = Executors.newFixedThreadPool(5);
		ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();
		Callable<Integer> task = () -> 42;
		
		Future<Integer> future = executor.submit(task);
		try {
			Integer result = future.get();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
