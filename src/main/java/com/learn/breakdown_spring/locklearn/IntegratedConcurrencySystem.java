package com.learn.breakdown_spring.locklearn;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class IntegratedConcurrencySystem {
	//1. volatile: system status directly seen by all thread
	private static volatile boolean isSystemActive = true;
	
	//2. Counter transaction without lock
	private static final AtomicInteger totalProcessed = new AtomicInteger(0);
	
	// 3. ReadWriteLock: Cache saldo (lots of read, one write)
	private static final ReadWriteLock priceLock = new ReentrantReadWriteLock();
	private static double sharedBalance = 1000.0;
	
	// 4. ReentrantLock: critical operation for fairness queue
	private static final Lock secureLock = new ReentrantLock();
	
	// 5. Semaphore: only 2 simulatans connection to bank API
	private static final Semaphore apiSemaphore = new Semaphore(2);
	
	private static int workerWorking = 3;
	
	// 6. CyclicBarrier: Wait workers at the "starting line"
	private static final CyclicBarrier startBarrier = new CyclicBarrier(workerWorking, 
	        () -> System.out.println(">>> All worker ready, starting to process!"));
	
	// 7. CountDownLatch: Wait worker finish before reporting
    private static final CountDownLatch finishLatch = new CountDownLatch(workerWorking);
    
    public static void main(String[] args) throws InterruptedException {
    	ExecutorService executor = Executors.newFixedThreadPool(3);
    	
    	for(int i=1; i<=3; i++) {
    		int workerId = i;
    		executor.execute(() -> {
    			try {
                    System.out.println("Worker " + workerId + ": preparing data...");
                    startBarrier.await(); // waiting others
                    
                    if (isSystemActive) {
                        processTransaction(workerId);
                    }
    			} catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    finishLatch.countDown(); // done reporting
                }
    		});
    		
    		finishLatch.await();	// waiting until 0
    		System.out.println(">>> Laporan Akhir: Total Transaksi = " + totalProcessed.get());
            System.out.println(">>> Saldo Akhir: " + getBalance());
            
            isSystemActive = false;
            executor.shutdown();
    	}
    }
    
    private static void processTransaction(int id) {
    	try {
    		// Menggunakan Semaphore (Batasan Resource)
    		apiSemaphore.acquire();
    		System.out.println("Worker " + id + ": Menghubungi API Bank...");
            Thread.sleep(500); // Simulasi delay API
            
            // Menggunakan ReentrantLock (Update Akun)
            secureLock.lock();
            try {
            	updateBalance(50.0);
                totalProcessed.incrementAndGet(); // Atomic update
                System.out.println("Worker " + id + ": Update saldo berhasil.");
            } finally {
            	secureLock.unlock();
            }
            
    	} catch(InterruptedException e) {
    		Thread.currentThread().interrupt();
    	} finally {
    		apiSemaphore.release();
    	}
    }
    
    private static void updateBalance(double amount) {
    	priceLock.readLock().lock();
    	try {
    		sharedBalance += amount;
    	} finally {
            priceLock.readLock().unlock();
        }
    }
    
    private static double getBalance() {
        priceLock.readLock().lock();
        try {
            return sharedBalance;
        } finally {
            priceLock.readLock().unlock();
        }
    }
}
