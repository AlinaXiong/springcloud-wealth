package com.wealth.notification.consumer;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

import com.wealth.common.event.PurchaseCompletedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class TradeEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(TradeEventConsumer.class);

    private final List<PurchaseCompletedEvent> recentEvents = new CopyOnWriteArrayList<>();

    @Bean
    Consumer<PurchaseCompletedEvent> tradeEvents() {
        return event -> {
            recentEvents.addFirst(event);
            if (recentEvents.size() > 20) {
                recentEvents.removeLast();
            }
            log.info("Consumed Kafka purchase event: orderId={}, customerId={}, productName={}, amount={}",
                    event.orderId(), event.customerId(), event.productName(), event.amount());
        };
    }

    public List<PurchaseCompletedEvent> recentEvents(Long customerId) {
        return recentEvents.stream()
                .filter(event -> customerId == null || customerId.equals(event.customerId()))
                .toList();
    }
}
