package com.example.fileupload;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.github.cdimascio.dotenv.Dotenv;

@SpringBootApplication
public class FileuploadApplication {

	public static void main(String[] args) {
		SpringApplication.run(FileuploadApplication.class, args);

		Dotenv dotenv = Dotenv.load();

		System.setProperty("APP_NAME", dotenv.get("APP_NAME"));

		

		System.out.println("APplication started");
	}

}
