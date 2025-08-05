package com.example.docker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DockerJenkinsIntegrationApplication {

	public static void main(String[] args) {
         System.out.println("Hello");
		SpringApplication.run(DockerJenkinsIntegrationApplication.class, args);
	}

}
