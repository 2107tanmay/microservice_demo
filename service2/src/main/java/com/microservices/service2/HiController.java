package com.microservices.service2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HiController {
    @GetMapping("/hi")
    public String hi() {
        return "Hi from Service 2 on port " + System.getProperty("server.port");
    }
}
