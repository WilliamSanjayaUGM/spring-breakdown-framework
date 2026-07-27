package com.learn.breakdown_spring.howtocreatethread;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ForkJoinPool;
import java.util.stream.LongStream;

public class MainAppCompletableFork {
	public static void main(String[] args) {
		// 1. Siapkan data dan Pool
		List<Long> data = LongStream.rangeClosed(1, 100).boxed().toList();
		ForkJoinPool customPool = new ForkJoinPool(4); //Pool with 4 thread
		
		// 2. Bungkus RecursiveTask dengan CompletableFuture
		CompletableFuture<Long> futureSum = CompletableFuture.supplyAsync(() -> {
			System.out.println("Memulai kalkulasi di: " + Thread.currentThread().getName());
			return customPool.invoke(new SumTask(data));
		}, customPool);
		
		// 3. Handle result async
		futureSum.thenAccept(result -> {
			System.out.println("Hasil Akhir: " + result);
		}).exceptionally(ex -> {
			System.err.println("Error: " + ex.getMessage());
            return null;
		});
		
		// Tunggu sebentar agar console tidak langsung tutup
		futureSum.join();
		customPool.shutdown();
	}
}
