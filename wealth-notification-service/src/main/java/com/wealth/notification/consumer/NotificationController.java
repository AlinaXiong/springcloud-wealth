package com.wealth.notification.consumer;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import com.wealth.common.api.ApiResponse;
import com.wealth.common.event.PurchaseCompletedEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final TradeEventConsumer tradeEventConsumer;

    public NotificationController(TradeEventConsumer tradeEventConsumer) {
        this.tradeEventConsumer = tradeEventConsumer;
    }

    @GetMapping
    public ApiResponse<List<Map<String, Object>>> list(@RequestParam(name = "customerId", defaultValue = "1") Long customerId) {
        return ApiResponse.success(List.of(
                Map.of(
                        "customerId", customerId,
                        "level", "INFO",
                        "title", "组合回顾提醒",
                        "content", "您的财富组合本周收益表现稳定，建议继续关注债券仓位。",
                        "time", LocalDateTime.now().minusHours(2).toString()
                ),
                Map.of(
                        "customerId", customerId,
                        "level", "WARN",
                        "title", "风险等级提示",
                        "content", "高波动产品占比已接近策略阈值，请关注风险承受能力匹配情况。",
                        "time", LocalDateTime.now().minusMinutes(30).toString()
                )
        ));
    }

    @GetMapping("/trade-events")
    public ApiResponse<List<PurchaseCompletedEvent>> tradeEvents(@RequestParam(name = "customerId", required = false) Long customerId) {
        return ApiResponse.success(tradeEventConsumer.recentEvents(customerId));
    }
}
