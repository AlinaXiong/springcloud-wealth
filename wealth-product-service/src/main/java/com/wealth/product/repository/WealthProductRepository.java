package com.wealth.product.repository;

import com.wealth.product.entity.WealthProduct;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WealthProductRepository extends JpaRepository<WealthProduct, Long> {
}
