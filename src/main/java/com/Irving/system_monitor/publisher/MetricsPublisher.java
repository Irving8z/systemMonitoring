package com.Irving.system_monitor.publisher;

import com.Irving.system_monitor.dto.SystemMetricsDto;
import com.Irving.system_monitor.service.MetricsService;
import com.Irving.system_monitor.websocket.MetricsWebSocketHandler;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class MetricsPublisher {
    private MetricsService metricsService;
    private MetricsWebSocketHandler metricsWebSocketHandler;
    private ObjectMapper objectMapper;

    public MetricsPublisher(MetricsService metricsService,MetricsWebSocketHandler metricsWebSocketHandler,
                            ObjectMapper objectMapper){
        this.metricsService = metricsService;
        this.metricsWebSocketHandler = metricsWebSocketHandler;
        this.objectMapper = objectMapper;
    }

    @Scheduled(fixedRate = 5000)
    public void sendMetrics() throws InterruptedException {
        SystemMetricsDto systemMetricsDto = metricsService.captureMetics();
        String jsonMetrics = objectMapper.writeValueAsString(systemMetricsDto);
        metricsWebSocketHandler.broadcast(jsonMetrics);
    }

}
