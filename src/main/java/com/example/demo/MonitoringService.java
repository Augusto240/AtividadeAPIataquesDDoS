package com.example.demo;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Service;

@Service
public class MonitoringService {

    private final AtomicInteger totalRequests = new AtomicInteger(0);
    private final ConcurrentHashMap<String, AtomicInteger> requestsByEndpoint = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, AtomicInteger> requestsByIp = new ConcurrentHashMap<>();

    public void register(String endpoint, String ip) {
        totalRequests.incrementAndGet();
        requestsByEndpoint.computeIfAbsent(endpoint, key -> new AtomicInteger(0)).incrementAndGet();
        requestsByIp.computeIfAbsent(ip, key -> new AtomicInteger(0)).incrementAndGet();
    }

    public int getTotalRequests() {
        return totalRequests.get();
    }

    public Map<String, Integer> getRequestsByEndpoint() {
        Map<String, Integer> snapshot = new HashMap<>();
        requestsByEndpoint.forEach((key, value) -> snapshot.put(key, value.get()));
        return snapshot;
    }

    public Map<String, Integer> getRequestsByIp() {
        Map<String, Integer> snapshot = new HashMap<>();
        requestsByIp.forEach((key, value) -> snapshot.put(key, value.get()));
        return snapshot;
    }

    public Map<String, Object> getSnapshot() {
        Map<String, Object> data = new HashMap<>();
        data.put("totalRequisicoes", getTotalRequests());
        data.put("porEndpoint", getRequestsByEndpoint());
        data.put("porIp", getRequestsByIp());
        return data;
    }
}

