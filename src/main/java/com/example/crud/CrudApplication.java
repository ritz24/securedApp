package com.example.crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.Arrays;
import java.util.stream.Collectors;

@SpringBootApplication
public class CrudApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext applicationContext= SpringApplication.run(CrudApplication.class, args);
//		String[] beanList=applicationContext.getBeanDefinitionNames();
//		Arrays.stream(beanList).sorted().forEach(System.out::println);
	}

}
