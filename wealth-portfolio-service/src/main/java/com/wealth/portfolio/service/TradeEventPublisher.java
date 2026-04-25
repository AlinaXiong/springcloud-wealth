package com.wealth.portfolio.service;

import com.wealth.common.event.PurchaseCompletedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

@Component
public class TradeEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(TradeEventPublisher.class);
    private static final String OUTPUT_BINDING = "tradeEvents-out-0";

    private final StreamBridge streamBridge;

    public TradeEventPublisher(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }

    public void publish(PurchaseCompletedEvent event) {
        try {
            boolean accepted = streamBridge.send(OUTPUT_BINDING, event);
            if (!accepted) {
                log.warn("Kafka trade event was not accepted by binding {}: {}", OUTPUT_BINDING, event);
            }
        } catch (RuntimeException exception) {
            log.warn("Kafka trade event publish failed, purchase flow will continue: {}", exception.getMessage());
        }
    }
}
