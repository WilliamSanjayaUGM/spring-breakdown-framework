package com.learn.breakdown_spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BreakdownSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(BreakdownSpringApplication.class, args);
	}
	
//	@Bean
//    public CommandLineRunner demo(OrderService orderService) {
//        return args -> {
//            System.out.println("--- Skenario Sukses ---");
//            orderService.placeOrder("Laptop Gaming", false);
//
//            System.out.println("\n--- Skenario Gagal ---");
//            try {
//                orderService.placeOrder("Mouse rusak", true);
//            } catch (Exception e) {
//                // Error ditangkap agar aplikasi tidak mati
//            }
//        };
//    }
}
