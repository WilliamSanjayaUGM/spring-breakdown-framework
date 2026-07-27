package com.learn.breakdown_spring.howtocreatethread;

import java.util.List;
import java.util.concurrent.RecursiveTask;

public class SumTask extends RecursiveTask<Long>{
	private final List<Long> numbers;
	private static final int THRESHOLD = 10;
	
	public SumTask(List<Long> numbers) {
		this.numbers = numbers;
	}

	@Override
	protected Long compute() {
		if(numbers.size() <= THRESHOLD) {
			return numbers.stream().mapToLong(Long::longValue).sum();
		} else {
			int mid = numbers.size() /2 ;
			
			SumTask leftTask = new SumTask(numbers.subList(0, mid));
			SumTask rightTask = new SumTask(numbers.subList(mid, numbers.size()));
			
			leftTask.fork();	// run in other thread asyncly
			long rightResult = rightTask.compute();	//do right
			long leftResult = leftTask.join();	//take result from left
			
			return leftResult + rightResult; 
		}
	}
}
