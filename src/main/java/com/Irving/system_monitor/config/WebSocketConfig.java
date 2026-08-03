package com.Irving.system_monitor.config;

import com.Irving.system_monitor.service.MetricsService;
import com.Irving.system_monitor.websocket.MetricsWebSocketHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private MetricsWebSocketHandler metricsWebSocketHandler;
    // contructor
    public WebSocketConfig(MetricsWebSocketHandler metricsWebSocketHandler){
        this.metricsWebSocketHandler = metricsWebSocketHandler;
    }


    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(metricsWebSocketHandler, "/ws-metrics")
                .setAllowedOrigins("*"); // Permite conexiones desde el frontend en localhost
    }
}
