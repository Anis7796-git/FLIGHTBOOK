package com.anhee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class Task7FlightApplication {

	public static void main(String[] args) {
		SpringApplication.run(Task7FlightApplication.class, args);
		
		
	}

}
