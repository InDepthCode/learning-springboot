package com.springcourse.learningyt;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LearningytApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(LearningytApplication.class, args);
	}

	public void run(String... args) throws Exception {
		Payment payment = new Payment();
		System.out.println(payment.pay());
	}

}
