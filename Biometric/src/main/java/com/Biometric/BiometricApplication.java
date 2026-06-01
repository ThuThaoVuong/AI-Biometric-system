package com.Biometric;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients

public class BiometricApplication {

	public static void main(String[] args) {
		SpringApplication.run(BiometricApplication.class, args);
	}

}
