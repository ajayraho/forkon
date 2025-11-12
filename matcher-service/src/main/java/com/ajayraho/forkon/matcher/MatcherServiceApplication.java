package com.ajayraho.forkon.matcher;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class MatcherServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(MatcherServiceApplication.class, args);
    }

    @RestController
    static class HealthController {
        @GetMapping("/")
        public String home() {
            return "Hello ForkOn! (auth-service)";
        }

        @GetMapping("/actuator/health")
        public String health() {
            // exposing actuator JSON at /actuator/health is default, but we also include a simple text endpoint
            return "OK";
        }
    }
}
