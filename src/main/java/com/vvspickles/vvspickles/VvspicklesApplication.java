package com.vvspickles.vvspickles;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableCaching
@EnableFeignClients
public class VvspicklesApplication {
	public static void main(String[] args) {
		SpringApplication.run(VvspicklesApplication.class, args);
	}
}
