package com.rabin.demo;
import org.springframework.web.bind.annotation.*;
    @RestController

public class InfoController {
    @GetMapping("/info")
    public String info(){
        return "Expense Tracker API v1";
    }
    @GetMapping("/user")
    public Users getUser(){
        return new Users(1, "Alex");
    }
    @GetMapping("/expense")
    public Expense getExpense(){
        return new Expense(1,"Food",300);
    }
}
    
