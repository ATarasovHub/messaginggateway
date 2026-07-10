package com.andriitarasov.messaginggateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class MessaginggatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(MessaginggatewayApplication.class, args);
	}

}
