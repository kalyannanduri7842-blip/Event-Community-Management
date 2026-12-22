package com.eventsphere;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.eventsphere.repository", considerNestedRepositories = true)
public class EventSphereApplication {
    public static void main(String[] args) {
        SpringApplication.run(EventSphereApplication.class, args);
    }
}
