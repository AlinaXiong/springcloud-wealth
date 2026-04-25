package com.wealth.portfolio.controller;

import com.wealth.common.api.ApiResponse;
import com.wealth.portfolio.dto.PortfolioSummaryResponse;
import com.wealth.portfolio.dto.PurchaseRequest;
import com.wealth.portfolio.dto.TradeOrderResponse;
import com.wealth.portfolio.service.PortfolioService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/portfolios")
public class PortfolioController {

    private final PortfolioService portfolioService;

    public PortfolioController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping("/{customerId}")
    public ApiResponse<PortfolioSummaryResponse> summary(@PathVariable("customerId") Long customerId) {
        return ApiResponse.success(portfolioService.getPortfolio(customerId));
    }

    @PostMapping("/purchase")
    public ApiResponse<TradeOrderResponse> purchase(@Valid @RequestBody PurchaseRequest request) {
        return ApiResponse.success("申购成功", portfolioService.purchase(request));
    }
}
