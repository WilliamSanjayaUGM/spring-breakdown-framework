package com.learn.breakdown_spring.howtocreatethread.futures;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class BlockingQueueExample {
	public static void main(String[] args) {
		ExecutorService executor = new ThreadPoolExecutor(
                2, 4, 60, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(10) // Antrean maksimal 10
        );
		
		CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
			return "Result from custom ThreadPool ";
		}, executor);
		
		future.thenAccept(System.out::println);
		executor.shutdown();
	}
}
