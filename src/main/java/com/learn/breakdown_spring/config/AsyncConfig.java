package com.learn.breakdown_spring.config;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import com.learn.breakdown_spring.context.ContextCopyDecorator;

@Configuration
public class AsyncConfig {
	
	@Bean(name = "taskExecutor")
	public Executor taskExecutor() {
		ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
		executor.setCorePoolSize(5);
		executor.setMaxPoolSize(10);
		executor.setQueueCapacity(25);
		executor.setThreadNamePrefix("MyAsync-");
		
		// put decorator here, saat @Async memastikan aduit log MDC tidak rusak, memastikan database multi-tenant thread async tidak kembali ke default
		// Menghindari NPE SecurityContextHolder.getContext().getAuthentication()
		executor.setTaskDecorator(new ContextCopyDecorator());
		
		// 1. CallerRunsPolicy (Direkomendasikan untuk keamanan data)
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        
        // 2. AbortPolicy (Default)
        // executor.setRejectedExecutionHandler(new ThreadPoolExecutor.AbortPolicy());
        
        // 3. DiscardPolicy
        // executor.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardPolicy());
        
        // 4. DiscardOldestPolicy
        // executor.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardOldestPolicy());
        executor.initialize();
        return executor;
	}
}
