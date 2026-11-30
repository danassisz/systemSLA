package com.ticket.systemSLA;



import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SystemSlaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SystemSlaApplication.class, args);
	}
}
