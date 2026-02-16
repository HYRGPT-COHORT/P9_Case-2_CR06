package com.issuemanagement.issue;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Main Spring Boot Application class for Issue Service.
 * Entry point for the Issue Service microservice.
 *
 * @EnableDiscoveryClient enables Eureka client registration and discovery.
 * @EnableFeignClients enables Feign clients for inter-service communication.
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class IssueServiceApplication {

	/**
	 * Main method to start the Issue Service application.
	 *
	 * @param args command-line arguments
	 */
	public static void main(String[] args) {
		SpringApplication.run(IssueServiceApplication.class, args);
	}

}
