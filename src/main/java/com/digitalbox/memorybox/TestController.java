package com.digitalbox.memorybox;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    
    @GetMapping("/hello")
    public String hello() {
        return "🎉 Digital Memory Box is Working!";
    }
}