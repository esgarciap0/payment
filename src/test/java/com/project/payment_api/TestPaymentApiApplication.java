package com.project.payment_api;

import org.springframework.boot.SpringApplication;
import org.testcontainers.utility.TestcontainersConfiguration;

public class TestPaymentApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(PaymentApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
