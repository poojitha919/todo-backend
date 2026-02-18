package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Hello Poojitha 👋 Spring Boot working!";
    }

    @GetMapping("/about")
    public String about() {
        return "This is my first Spring Boot project 💻";
    }

    @GetMapping("/contact")
    public String contact() {
        return "Contact: poojitha@example.com 📧";
    }
}
