package com.example.demo;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final MonitoringService monitoringService;

    public ApiController(MonitoringService monitoringService) {
        this.monitoringService = monitoringService;
    }

    @GetMapping("/status")
    public Map<String, Object> status() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", "ok");
        response.put("mensagem", "API ativa");
        response.put("totalRequisicoes", monitoringService.getTotalRequests());
        return response;
    }

    @GetMapping("/dados")
    public Map<String, Object> dados() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("curso", "Teste de Software");
        response.put("tema", "API sob ataque DDoS");
        response.put("hora", System.currentTimeMillis());
        return response;
    }

    @PostMapping("/processar")
    public Map<String, Object> processar(@RequestBody(required = false) Map<String, Object> payload) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("resultado", "processado");
        response.put("recebido", payload == null ? new LinkedHashMap<String, Object>() : payload);
        return response;
    }

    @GetMapping("/monitoramento")
    public Map<String, Object> monitoramento() {
        return monitoringService.getSnapshot();
    }
}

