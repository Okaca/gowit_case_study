package com.example.mockapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/") // Handles GET requests to http://localhost:8080/
    public String sayHello() {
        return "Hello World";
    }
}