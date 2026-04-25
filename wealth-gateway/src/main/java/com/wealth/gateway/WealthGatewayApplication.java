package com.wealth.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.wealth")
public class WealthGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(WealthGatewayApplication.class, args);
    }
}
