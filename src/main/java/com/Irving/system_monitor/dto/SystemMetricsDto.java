package com.Irving.system_monitor.dto;

public class SystemMetricsDto {

    private double cpuUsagePercentage;
    private long usedMemoryBytes;
    private long totalMemoryBytes;
    private long usedMemoryGb;
    private long totalMemoryGb;
    private double memoryUsagePercentage;
    private long netBytesSent;
    private long netBytesRecv;
    private long timestamp;

    public  SystemMetricsDto(){
        // constructor empty
    }


    public double getCpuUsagePercentage() {
        return cpuUsagePercentage;
    }

    public void setCpuUsagePercentage(double cpuUsagePercentage) {
        this.cpuUsagePercentage = cpuUsagePercentage;
    }

    public long getUsedMemoryBytes() {
        return usedMemoryBytes;
    }

    public void setUsedMemoryBytes(long usedMemoryBytes) {
        this.usedMemoryBytes = usedMemoryBytes;
    }

    public long getTotalMemoryBytes() {
        return totalMemoryBytes;
    }

    public void setTotalMemoryBytes(long totalMemoryBytes) {
        this.totalMemoryBytes = totalMemoryBytes;
    }

    public double getMemoryUsagePercentage() {
        return memoryUsagePercentage;
    }

    public void setMemoryUsagePercentage(double memoryUsagePercentage) {
        this.memoryUsagePercentage = memoryUsagePercentage;
    }

    public long getNetBytesSent() {
        return netBytesSent;
    }

    public void setNetBytesSent(long netBytesSent) {
        this.netBytesSent = netBytesSent;
    }

    public long getNetBytesRecv() {
        return netBytesRecv;
    }

    public void setNetBytesRecv(long netBytesRecv) {
        this.netBytesRecv = netBytesRecv;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }


    public long getUsedMemoryGb() {
        return usedMemoryGb;
    }

    public void setUsedMemoryGb(long usedMemoryGb) {
        this.usedMemoryGb = usedMemoryGb;
    }

    public long getTotalMemoryGb() {
        return totalMemoryGb;
    }

    public void setTotalMemoryGb(long totalMemoryGb) {
        this.totalMemoryGb = totalMemoryGb;
    }

    @Override
    public String toString() {
        return "SystemMetricsDto{" +
                "cpuUsagePercentage=" + cpuUsagePercentage +
                ", usedMemoryBytes=" + usedMemoryBytes +
                ", totalMemoryBytes=" + totalMemoryBytes +
                ", usedMemoryGb=" + usedMemoryGb +
                ", totalMemoryGb=" + totalMemoryGb +
                ", memoryUsagePercentage=" + memoryUsagePercentage +
                ", netBytesSent=" + netBytesSent +
                ", netBytesRecv=" + netBytesRecv +
                ", timestamp=" + timestamp +
                '}';
    }
}
