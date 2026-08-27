package com.karthi.springdemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @GetMapping("/")
    public String greet() {
        return "Hello World!";
    }

    @GetMapping("/name")
    public String name() {
        return "Hello World! By kk";
    }

    @GetMapping("/test")
    public String test() {
        return "This is a test!";
    }
}
