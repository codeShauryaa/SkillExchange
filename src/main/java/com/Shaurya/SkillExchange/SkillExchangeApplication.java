package com.Shaurya.SkillExchange;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.MongoTransactionManager;

@SpringBootApplication
public class SkillExchangeApplication {

	public static void main(String[] args) {
		System.setProperty("spring.data.mongodb.uri",
				"mongodb+srv://shaurya:shaurya123@shanu.nel5oxj.mongodb.net/shanu?retryWrites=true&w=majority&appName=Shanu");
		SpringApplication.run(SkillExchangeApplication.class, args);
	}
}