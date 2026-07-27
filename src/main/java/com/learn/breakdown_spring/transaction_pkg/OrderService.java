package com.learn.breakdown_spring.transaction_pkg;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
	
	@MyTransactional
	public void placeOrder(String item, boolean fail) {
		System.out.println("-> Sedang memproses pesanan: " + item);
        if (fail) {
            throw new RuntimeException("Stok habis mendadak!");
        }
	}
}
