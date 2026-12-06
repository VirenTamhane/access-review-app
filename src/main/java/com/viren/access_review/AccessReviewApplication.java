package com.viren.access_review;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AccessReviewApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccessReviewApplication.class, args);
	}

	@Bean 
	CommandLineRunner seedData(AccessRecordRepository repository) {
		return args -> {
			if(repository.count() == 0) {
				repository.save(new AccessRecord("alice", "Payroll System", "Admin", "PENDING"));
				repository.save(new AccessRecord("bob", "CRM", "Read-Only", "PENDING"));
				repository.save(new AccessRecord("carol", "HR Portal", "Editor", "PENDING"));
				repository.save(new AccessRecord("dave", "Finance DB", "Admin", "PENDING"));
			}
		};
	}

}
