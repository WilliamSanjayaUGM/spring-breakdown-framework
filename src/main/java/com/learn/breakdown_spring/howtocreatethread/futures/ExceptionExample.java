package com.learn.breakdown_spring.howtocreatethread.futures;

import java.util.concurrent.CompletableFuture;

public class ExceptionExample {
	public static void main(String[] args) {
		CompletableFuture.supplyAsync(() -> {
			if(true) {
				throw new RuntimeException("Database connection interrupted");
			}
			return "Success";
		})
		.exceptionally(ex -> {
			 // Log Error and give default fallback
            System.err.println("Terjadi kesalahan: " + ex.getMessage());
            return "Data Cadangan (Fallback)"; 
		})
		.thenAccept(result -> {
            System.out.println("Hasil Akhir: " + result);
        });
	}
}
