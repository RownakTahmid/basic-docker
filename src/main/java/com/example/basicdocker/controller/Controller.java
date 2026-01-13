package com.example.basicdocker.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/containerized")
public class Controller {
    @GetMapping("/home")
    public String home() {
        return "Welcome to a containerized world!!";
    }
}
