package com.learn.breakdown_spring.listener;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class StartupListener {
	
	@EventListener(ApplicationReadyEvent.class)
	public void onApplicationReady() {
		// Impact: Kode ini jalan HANYA SAAT aplikasi sudah 100% siap
        System.out.println("Aplikasi Berhasil Berjalan! Memulai sinkronisasi cache...");
        initializeCache();
	}
	
	private void initializeCache() {
		
	}
}
