package com.wealth.portfolio.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.wealth.common.api.ApiResponse;
import com.wealth.common.api.CustomerView;
import com.wealth.common.api.ProductView;
import com.wealth.common.event.PurchaseCompletedEvent;
import com.wealth.portfolio.client.CustomerClient;
import com.wealth.portfolio.client.ProductClient;
import com.wealth.portfolio.dto.HoldingResponse;
import com.wealth.portfolio.dto.PortfolioSummaryResponse;
import com.wealth.portfolio.dto.PurchaseRequest;
import com.wealth.portfolio.dto.TradeOrderResponse;
import com.wealth.portfolio.entity.PortfolioHolding;
import com.wealth.portfolio.entity.TradeOrder;
import com.wealth.portfolio.repository.PortfolioHoldingRepository;
import com.wealth.portfolio.repository.TradeOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PortfolioService {

    private final CustomerClient customerClient;
    private final ProductClient productClient;
    private final PortfolioHoldingRepository holdingRepository;
    private final TradeOrderRepository orderRepository;
    private final TradeEventPublisher tradeEventPublisher;

    public PortfolioService(
            CustomerClient customerClient,
            ProductClient productClient,
            PortfolioHoldingRepository holdingRepository,
            TradeOrderRepository orderRepository,
            TradeEventPublisher tradeEventPublisher
    ) {
        this.customerClient = customerClient;
        this.productClient = productClient;
        this.holdingRepository = holdingRepository;
        this.orderRepository = orderRepository;
        this.tradeEventPublisher = tradeEventPublisher;
    }

    public PortfolioSummaryResponse getPortfolio(Long customerId) {
        CustomerView customer = requireSuccess(customerClient.getCustomer(customerId), "无法查询客户信息");
        List<PortfolioHolding> holdings = holdingRepository.findByCustomerId(customerId);
        List<TradeOrder> orders = orderRepository.findTop10ByCustomerIdOrderByCreatedAtDesc(customerId);

        BigDecimal totalInvested = holdings.stream()
                .map(PortfolioHolding::getInvestedAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalCurrent = holdings.stream()
                .map(PortfolioHolding::getCurrentValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new PortfolioSummaryResponse(
                customer,
                totalInvested,
                totalCurrent,
                holdings.stream().map(this::toHoldingResponse).toList(),
                orders.stream().map(this::toOrderResponse).toList()
        );
    }

    @Transactional
    public TradeOrderResponse purchase(PurchaseRequest request) {
        CustomerView customer = requireSuccess(customerClient.getCustomer(request.customerId()), "客户校验失败");
        ProductView product = requireSuccess(productClient.getProduct(request.productId()), "产品校验失败");

        if (Boolean.FALSE.equals(product.enabled())) {
            throw new IllegalArgumentException("当前产品已停售");
        }
        if (customer.availableBalance().compareTo(request.amount()) < 0) {
            throw new IllegalArgumentException("客户可用资金不足");
        }

        BigDecimal quantity = request.amount()
                .divide(product.nav(), 4, RoundingMode.HALF_UP);
        BigDecimal currentValue = quantity.multiply(product.nav()).setScale(2, RoundingMode.HALF_UP);

        PortfolioHolding holding = holdingRepository.findByCustomerIdAndProductId(request.customerId(), request.productId())
                .orElseGet(() -> new PortfolioHolding(
                        null,
                        request.customerId(),
                        request.productId(),
                        product.name(),
                        BigDecimal.ZERO.setScale(4, RoundingMode.HALF_UP),
                        BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP),
                        BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP),
                        LocalDateTime.now()
                ));
        holding.increase(quantity, request.amount(), holding.getCurrentValue().add(currentValue));
        holdingRepository.save(holding);

        TradeOrder order = orderRepository.save(new TradeOrder(
                null,
                request.customerId(),
                request.productId(),
                product.name(),
                request.amount().setScale(2, RoundingMode.HALF_UP),
                quantity,
                "SUCCESS",
                LocalDateTime.now()
        ));
        tradeEventPublisher.publish(new PurchaseCompletedEvent(
                UUID.randomUUID().toString(),
                order.getId(),
                order.getCustomerId(),
                order.getProductId(),
                order.getProductName(),
                order.getAmount(),
                order.getQuantity(),
                order.getCreatedAt()
        ));
        return toOrderResponse(order);
    }

    private HoldingResponse toHoldingResponse(PortfolioHolding holding) {
        return new HoldingResponse(
                holding.getProductId(),
                holding.getProductName(),
                holding.getQuantity(),
                holding.getInvestedAmount(),
                holding.getCurrentValue(),
                holding.getLastUpdated()
        );
    }

    private TradeOrderResponse toOrderResponse(TradeOrder order) {
        return new TradeOrderResponse(
                order.getId(),
                order.getCustomerId(),
                order.getProductId(),
                order.getProductName(),
                order.getAmount(),
                order.getQuantity(),
                order.getStatus(),
                order.getCreatedAt()
        );
    }

    private <T> T requireSuccess(ApiResponse<T> response, String message) {
        if (response == null || !response.success() || response.data() == null) {
            throw new IllegalStateException(message + "，原因: " + (response == null ? "远程响应为空" : response.message()));
        }
        return response.data();
    }
}
