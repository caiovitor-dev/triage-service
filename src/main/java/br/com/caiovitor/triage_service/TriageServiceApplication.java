package br.com.caiovitor.triage_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class TriageServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(TriageServiceApplication.class, args);
	}

}
