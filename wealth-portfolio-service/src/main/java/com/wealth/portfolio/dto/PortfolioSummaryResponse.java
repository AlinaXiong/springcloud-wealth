package com.wealth.portfolio.dto;

import java.math.BigDecimal;
import java.util.List;

import com.wealth.common.api.CustomerView;

public record PortfolioSummaryResponse(
        CustomerView customer,
        BigDecimal totalInvestedAmount,
        BigDecimal totalCurrentValue,
        List<HoldingResponse> holdings,
        List<TradeOrderResponse> recentOrders
) {
}
