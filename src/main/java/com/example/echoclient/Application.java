package com.example.echoclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.service.registry.ImportHttpServices;

@SpringBootApplication
@ImportHttpServices(group = "echo", types = EchoService.class)
public class Application {

	static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
}
