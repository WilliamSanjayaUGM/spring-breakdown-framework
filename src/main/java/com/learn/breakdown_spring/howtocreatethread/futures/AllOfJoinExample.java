package com.learn.breakdown_spring.howtocreatethread.futures;

import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AllOfJoinExample {
	
	public static void main(String[] args) {
		// 1. Define async tasks
		CompletableFuture<String> task1 = CompletableFuture.supplyAsync(() -> {
			sleep(1000); return "Data User";
		});
		
		CompletableFuture<String> task2 = CompletableFuture.supplyAsync(() -> {
			sleep(2000); return "Data Product";
		});
		
		CompletableFuture<String> task3 = CompletableFuture.supplyAsync(() -> {
			sleep(1500); return "Data Stock";
		});
		
		// 2. Gunakan allOf untuk menunggu SEMUA selesai
        CompletableFuture<Void> allTasks = CompletableFuture.allOf(task1, task2, task3);
        
        // 3. Gunakan join() untuk menunggu secara blocking sampai allOf selesai
        allTasks.join();
        
        System.out.println("Semua task selesai, sekarang ambil hasilnya:");
        
        String result = Stream.of(task1, task2, task3)
        		.map(CompletableFuture::join)
        		.collect(Collectors.joining(", "));
        
        System.out.println("Hasil Akhir: " + result);
	}
	
	private static void sleep(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) {}
    }
}
