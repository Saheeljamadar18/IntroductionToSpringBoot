package com.firstproject.introduction.Introductiontospringboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IntroductiontospringbootApplication implements CommandLineRunner {
	//to notify the springboot
@Autowired
	Apple apple1;
@Autowired
   Apple apple2;
	//itz the static
	@Autowired
	DBservice dBservice;
	public static void main(String[] args) {

		 SpringApplication.run(IntroductiontospringbootApplication.class, args);


	}

	//it is the non static
	@Override
	public void run(String... args) throws Exception {
		System.out.println(dBservice.getData());
//		apple1.eatApple();
//		apple2.eatApple();
	}
}
