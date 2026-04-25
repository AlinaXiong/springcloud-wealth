package com.wealth.portfolio.client;

import com.wealth.common.api.ApiResponse;
import com.wealth.common.api.CustomerView;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class CustomerClientFallbackFactory implements FallbackFactory<CustomerClient> {

    @Override
    public CustomerClient create(Throwable cause) {
        return id -> ApiResponse.fail("客户服务暂时不可用: " + cause.getMessage());
    }
}
