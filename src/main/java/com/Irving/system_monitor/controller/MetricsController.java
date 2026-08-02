package com.Irving.system_monitor.controller;


import com.Irving.system_monitor.dto.SystemMetricsDto;
import com.Irving.system_monitor.service.MetricsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/system-monitor")
public class MetricsController {

    @Autowired
    private MetricsService metricsService;


    @GetMapping("/metrics")
    public ResponseEntity<SystemMetricsDto> getTest() throws InterruptedException {
        SystemMetricsDto metricsDto = new SystemMetricsDto();
        metricsDto = metricsService.captureMetics();
        return ResponseEntity.ok(metricsDto);
    }

}
