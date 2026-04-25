package com.wealth.portfolio.client;

import com.wealth.common.api.ApiResponse;
import com.wealth.common.api.CustomerView;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "wealth-customer-service", fallbackFactory = CustomerClientFallbackFactory.class)
public interface CustomerClient {

    @GetMapping("/api/customers/{id}")
    ApiResponse<CustomerView> getCustomer(@PathVariable("id") Long id);
}
