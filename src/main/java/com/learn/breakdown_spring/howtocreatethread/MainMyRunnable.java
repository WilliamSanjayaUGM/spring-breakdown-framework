package com.learn.breakdown_spring.howtocreatethread;

public class MainMyRunnable {
	public static void main(String[] args) {
		MyRunnable runnable = new MyRunnable();
		
		Thread t = new Thread(runnable);
		t.start();
		
		Thread thread = new Thread(() -> {
			System.out.println("Thread sedang berjalan: " + Thread.currentThread().getName());
		});
		thread.start();
	}
}
