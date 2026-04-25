package com.wealth.notification;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.wealth")
public class WealthNotificationApplication {

    public static void main(String[] args) {
        SpringApplication.run(WealthNotificationApplication.class, args);
    }
}
