package com.zplus.kessebohmer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.zplus.kessebohmer")
public class KessebohmerApplication {
	public static void main(String[] args) {
		SpringApplication.run(KessebohmerApplication.class, args);
    System.out.println("  KessebohmerApplication is running  ");
	}
}
