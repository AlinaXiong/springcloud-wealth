package com.wealth.portfolio.repository;

import java.util.List;
import java.util.Optional;

import com.wealth.portfolio.entity.PortfolioHolding;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PortfolioHoldingRepository extends JpaRepository<PortfolioHolding, Long> {

    List<PortfolioHolding> findByCustomerId(Long customerId);

    Optional<PortfolioHolding> findByCustomerIdAndProductId(Long customerId, Long productId);
}
