package com.rabin.demo;

import org.springframework.web.bind.annotation.*;
@RestController

public class HelloController {
    @GetMapping("/hello")
    public String hello(){
        return "Tere bhai ka first Spring Boot";
    }
}
