package com.Irving.system_monitor.service;

import com.Irving.system_monitor.dto.SystemMetricsDto;
import org.springframework.stereotype.Service;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.HardwareAbstractionLayer;
import oshi.hardware.NetworkIF;

@Service
public class MetricsService {
    private static long BYTES_TO_GB = 1073741824;
    private final HardwareAbstractionLayer hal;
    private long[] prevCpuTicks; // Variable de clase para almacenar la "foto anterior"

    public MetricsService(){
        SystemInfo systemInfo = new SystemInfo();
        this.hal = systemInfo.getHardware();
        // se obtiene los datos de inicio del servicio...
        prevCpuTicks = hal.getProcessor().getSystemCpuLoadTicks();
    }

    public SystemMetricsDto captureMetics() throws InterruptedException {
        SystemMetricsDto systemMetricsDto = new SystemMetricsDto();
        CentralProcessor processor = hal.getProcessor();

        // cpu usage
        double cpuUsage = processor.getSystemCpuLoadBetweenTicks(this.prevCpuTicks) * 100;
        this.prevCpuTicks = processor.getSystemCpuLoadTicks();
        systemMetricsDto.setCpuUsagePercentage(cpuUsage);

        // memoryBytes
        long memoryTotal = hal.getMemory().getTotal();
        long memoryAvailable = hal.getMemory().getAvailable();
        long memoryOcuped = memoryTotal - memoryAvailable;

        systemMetricsDto.setTotalMemoryBytes(memoryTotal);
        systemMetricsDto.setTotalMemoryGb(memoryTotal / BYTES_TO_GB);
        systemMetricsDto.setUsedMemoryBytes(memoryOcuped);
        systemMetricsDto.setUsedMemoryGb(memoryOcuped / BYTES_TO_GB);

        double memoryUsagePorcentaje = (double) (memoryOcuped * 100) / memoryTotal;
        systemMetricsDto.setMemoryUsagePercentage(memoryUsagePorcentaje);

        completeBytesSendRecv(hal,systemMetricsDto);

        //timeStamp
        long timestamp = System.currentTimeMillis();
        systemMetricsDto.setTimestamp(System.currentTimeMillis());
        return systemMetricsDto;
    }

    private void completeBytesSendRecv(HardwareAbstractionLayer hal, SystemMetricsDto metricsDto){
        long netBytesSent = 0;
        long netBytesRecv = 0;
        for (NetworkIF networkIF : hal.getNetworkIFs()) {
            networkIF.updateAttributes();

            netBytesSent += networkIF.getBytesSent();
            netBytesRecv += networkIF.getBytesRecv();
        }
        metricsDto.setNetBytesSent(netBytesSent);
        metricsDto.setNetBytesRecv(netBytesRecv);
    }



}
