package com.wealth.portfolio.client;

import com.wealth.common.api.ApiResponse;
import com.wealth.common.api.ProductView;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "wealth-product-service", fallbackFactory = ProductClientFallbackFactory.class)
public interface ProductClient {

    @GetMapping("/api/products/{id}")
    ApiResponse<ProductView> getProduct(@PathVariable("id") Long id);
}
