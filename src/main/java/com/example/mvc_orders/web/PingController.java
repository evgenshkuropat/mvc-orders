package com.example.mvc_orders.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PingController {

    // 4.1 GET http://localhost:8080/ping -> "OK"
    @GetMapping("/ping")
    public String ping() {
        return "OK";
    }
}