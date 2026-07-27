package com.learn.breakdown_spring.service;

public class ReportService {
	private String format;

    public void setFormat(String format) {
        this.format = format;
    }

    public void generate() {
        System.out.println("Menghasilkan laporan dalam format: " + format);
    }
}
