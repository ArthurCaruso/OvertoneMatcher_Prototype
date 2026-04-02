package com.arthur.protoharm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProtoharmApplication {

	public static void main(String[] args) {

		for (int i = 0; i < 5; i++) {
			System.out.println(i);
		}
		SpringApplication.run(ProtoharmApplication.class, args);
	}

}
