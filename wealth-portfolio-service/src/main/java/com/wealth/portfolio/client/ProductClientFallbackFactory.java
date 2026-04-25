package com.wealth.portfolio.client;

import com.wealth.common.api.ApiResponse;
import com.wealth.common.api.ProductView;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class ProductClientFallbackFactory implements FallbackFactory<ProductClient> {

    @Override
    public ProductClient create(Throwable cause) {
        return id -> ApiResponse.fail("产品服务暂时不可用: " + cause.getMessage());
    }
}
