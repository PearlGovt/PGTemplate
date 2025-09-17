package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class PgTemplateApplication {

	public static void main(String[] args) {
		SpringApplication.run(PgTemplateApplication.class, args);
	}
	@Bean
	public RestTemplate Rest() {
	return new RestTemplate();
}

}
