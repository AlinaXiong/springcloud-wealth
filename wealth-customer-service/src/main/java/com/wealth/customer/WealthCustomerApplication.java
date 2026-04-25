package com.wealth.customer;

import java.math.BigDecimal;
import java.util.List;

import com.wealth.customer.entity.Customer;
import com.wealth.customer.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication(scanBasePackages = "com.wealth")
public class WealthCustomerApplication {

    public static void main(String[] args) {
        SpringApplication.run(WealthCustomerApplication.class, args);
    }

    @Bean
    CommandLineRunner customerSeeder(CustomerRepository customerRepository) {
        return args -> {
            if (customerRepository.count() == 0) {
                customerRepository.saveAll(List.of(
                        new Customer(null, "Alice Chen", "LOW", new BigDecimal("300000.00"), "alice@example.com"),
                        new Customer(null, "Bob Wang", "MEDIUM", new BigDecimal("500000.00"), "bob@example.com"),
                        new Customer(null, "Cathy Li", "HIGH", new BigDecimal("1200000.00"), "cathy@example.com")
                ));
            }
        };
    }
}
