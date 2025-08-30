package com.cts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.cts.client")
public class EmpShiftSwapApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmpShiftSwapApplication.class, args);
	}

}

