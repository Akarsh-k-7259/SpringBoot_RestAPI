package com.example.demo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HelloController {
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, Spring Boot REST API!";
    }
    
    @PostMapping("/greet")
    public String greetUser(@RequestBody String name) {
        return "Hello, " + name + "!";

    }
}
    
    