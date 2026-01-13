package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

    @GetMapping("/")
    public String hello() {
        return "Hello World";
    }

    // Route 1
    @GetMapping("/about")
    public String about() {
        return "This is About Page of Rahul";
    }

    // Route 2
    @GetMapping("/contact")
    public String contact() {
        return "Contact us at: support@example.com";
    }
}
