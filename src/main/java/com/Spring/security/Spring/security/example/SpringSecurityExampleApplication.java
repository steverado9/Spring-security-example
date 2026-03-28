package com.Spring.security.Spring.security.example;

import com.Spring.security.Spring.security.example.springSecurityTesting.entity.User;
import com.Spring.security.Spring.security.example.springSecurityTesting.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringSecurityExampleApplication implements CommandLineRunner {

	@Autowired
	UserRepo userRepo;

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityExampleApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

			User user1 = new User("stephen", "Stephen123", "USER");

			userRepo.save(user1);

			System.out.println("Default admin user created sucessfully");

	}
}
