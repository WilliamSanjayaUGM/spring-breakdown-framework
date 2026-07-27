package com.learn.breakdown_spring.howtocreatethread.futures;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ForkJoinPool;

public class ForkJoinExample {
	public static void main(String[] args) {
		ForkJoinPool customPool = new ForkJoinPool(4);
		
		CompletableFuture.supplyAsync(() -> {
			return "Data from ForkJoinPool";
		}, customPool)
		.thenAccept(System.out::println);
		
		customPool.shutdown();
	}
}
