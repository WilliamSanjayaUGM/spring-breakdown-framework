package com.learn.breakdown_spring.locklearn;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class LocksType {
	public static void main(String[] args) {
		int balance=0;
		//2. ReentrantLock
		Lock lock = new ReentrantLock(true);	// fairness lock
		lock.lock();
		try {
			balance +=100;
		} finally {
			lock.unlock();
		}
		if(lock.tryLock()) { // try lock
			try {
				// critical
			} finally {
				lock.unlock();
			}
		}
		
		//3. Readwritelock -> many thread read, few write
		ReadWriteLock lockRw = new ReentrantReadWriteLock();
		lockRw.readLock().lock();
		
		//4. Atomic Integer
		AtomicInteger counter = new AtomicInteger(10);
		counter.incrementAndGet(); // use cas internally (compare-and-swap_
		
		//5. CountdownLatch -> coordination ability, to allow threads to wait until N tasks complete
		CountDownLatch latch = new CountDownLatch(3);
		latch.countDown();
//		latch.await();
		
		//6. Cyclic barrier -> allow thread to wait each other at a barrier point
		CyclicBarrier barrier = new CyclicBarrier(3);
//		barrier.await();
		
		//7. semaphore -> controls access to a limited resource pool
		Semaphore semaphore = new Semaphore(3);
		try {	// acquire permit
			semaphore.acquire();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			semaphore.release();
		}
		
		// volatile, ensures visibility & ordering
	}
}
