package com.example.sseobom;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
// SseobomRepository 안쪽에 들어 있는 리포지토리 인터페이스를 인식하기 위해 필요
@EnableJpaRepositories(considerNestedRepositories = true)
public class SseobomApplication {

	public static void main(String[] args) {
		SpringApplication.run(SseobomApplication.class, args);
	}

}
