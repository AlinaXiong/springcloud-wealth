package com.wealth.portfolio;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.wealth.portfolio.entity.PortfolioHolding;
import com.wealth.portfolio.entity.TradeOrder;
import com.wealth.portfolio.repository.PortfolioHoldingRepository;
import com.wealth.portfolio.repository.TradeOrderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@EnableFeignClients
@SpringBootApplication(scanBasePackages = "com.wealth")
public class WealthPortfolioApplication {

    public static void main(String[] args) {
        SpringApplication.run(WealthPortfolioApplication.class, args);
    }

    @Bean
    CommandLineRunner portfolioSeeder(PortfolioHoldingRepository holdingRepository, TradeOrderRepository orderRepository) {
        return args -> {
            if (holdingRepository.count() == 0) {
                holdingRepository.saveAll(List.of(
                        new PortfolioHolding(null, 1L, 1L, "稳健固收增强", new BigDecimal("1200.0000"), new BigDecimal("1228.08"), new BigDecimal("1228.08"), LocalDateTime.now()),
                        new PortfolioHolding(null, 2L, 2L, "均衡精选混合", new BigDecimal("800.0000"), new BigDecimal("960.00"), new BigDecimal("999.04"), LocalDateTime.now())
                ));
            }
            if (orderRepository.count() == 0) {
                orderRepository.saveAll(List.of(
                        new TradeOrder(null, 1L, 1L, "稳健固收增强", new BigDecimal("1228.08"), new BigDecimal("1200.0000"), "SUCCESS", LocalDateTime.now().minusDays(5)),
                        new TradeOrder(null, 2L, 2L, "均衡精选混合", new BigDecimal("960.00"), new BigDecimal("800.0000"), "SUCCESS", LocalDateTime.now().minusDays(2))
                ));
            }
        };
    }
}
