package com.example.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import java.util.Map;

@SpringBootApplication
@RestController
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }

    @GetMapping("/manage/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP"));
    }

    @GetMapping("/api/v1/flights")
    public ResponseEntity<String> getFlights() {
        // Заглушка для API flights
        return ResponseEntity.ok("[]");
    }

    @GetMapping("/api/v1/me")
    public ResponseEntity<String> getUser() {
        // Заглушка для API me
        return ResponseEntity.ok("{}");
    }

    @GetMapping("/api/v1/tickets")
    public ResponseEntity<String> getTickets() {
        // Заглушка для API tickets
        return ResponseEntity.ok("[]");
    }

    @GetMapping("/api/v1/privilege")
    public ResponseEntity<String> getPrivilege() {
        // Заглушка для API privilege
        return ResponseEntity.ok("{}");
    }
}