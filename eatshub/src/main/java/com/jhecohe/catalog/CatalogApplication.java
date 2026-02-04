package com.jhecohe.catalog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.jhecohe.catalog.repository.RestaurantRepository;

@SpringBootApplication
public class CatalogApplication implements CommandLineRunner{

	@Autowired
	RestaurantRepository repository;
	
	public static void main(String[] args) {
		SpringApplication.run(CatalogApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		repository.findAll()
			.doOnNext(System.out::println)
			.subscribe();
	}
	
}
