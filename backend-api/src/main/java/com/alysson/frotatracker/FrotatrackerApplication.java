package com.alysson.frotatracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class FrotatrackerApplication {

	public static void main(String[] args) {
		SpringApplication.run(FrotatrackerApplication.class, args);
	}

}
