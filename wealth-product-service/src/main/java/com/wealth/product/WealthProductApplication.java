package com.wealth.product;

import java.math.BigDecimal;
import java.util.List;

import com.wealth.product.entity.WealthProduct;
import com.wealth.product.repository.WealthProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;

@EnableCaching
@SpringBootApplication(scanBasePackages = "com.wealth")
public class WealthProductApplication {

    public static void main(String[] args) {
        SpringApplication.run(WealthProductApplication.class, args);
    }

    @Bean
    CommandLineRunner productSeeder(WealthProductRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.saveAll(List.of(
                        new WealthProduct(null, "FND001", "稳健固收增强", "FIXED_INCOME", "LOW", new BigDecimal("1.0234"), new BigDecimal("4.80"), true),
                        new WealthProduct(null, "FND002", "均衡精选混合", "HYBRID", "MEDIUM", new BigDecimal("1.2488"), new BigDecimal("8.20"), true),
                        new WealthProduct(null, "FND003", "成长精选权益", "EQUITY", "HIGH", new BigDecimal("1.6350"), new BigDecimal("12.60"), true)
                ));
            }
        };
    }
}
