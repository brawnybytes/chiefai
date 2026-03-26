package com.proximus.chiefai;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class ChiefaiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ChiefaiApplication.class, args);
	}

}
