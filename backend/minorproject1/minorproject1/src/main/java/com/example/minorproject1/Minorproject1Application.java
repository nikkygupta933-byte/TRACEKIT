package com.example.minorproject1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages="com.example.minorproject1")
public class Minorproject1Application {

	public static void main(String[] args) {
		SpringApplication.run(Minorproject1Application.class, args);
	}

}
