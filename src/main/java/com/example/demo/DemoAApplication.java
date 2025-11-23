package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@SpringBootApplication
@RestController
public class DemoAApplication {

    private static final Logger log = LoggerFactory.getLogger(DemoAApplication.class);
	public static void main(String[] args) {
		SpringApplication.run(DemoAApplication.class, args);
	}

    @GetMapping("/order")
    public Map<String, Object> order() {
        log.info("Processing order request in Service A");
        RestTemplate rest = new RestTemplate();
        Map response = rest.getForObject("http://localhost:8081/process", Map.class);
        return Map.of("order_status", "processed", "details", response);
    }

}
