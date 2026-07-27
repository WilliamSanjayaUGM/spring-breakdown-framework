package com.learn.breakdown_spring.howtocreatethread;

public class MyRunnable implements Runnable{

	@Override
	public void run() {
		System.out.println("Thread sedang berjalan: " + Thread.currentThread().getName());
	}

}
