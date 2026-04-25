package com.wealth.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.wealth")
public class WealthAuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(WealthAuthApplication.class, args);
    }
}
