package com.example.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/greeting")
    public HelloResponse greeting(@RequestParam(required = false) String name) {
        String message = (name != null && !name.isBlank())
            ? "Hello, " + name + "!"
            : "Hello, World!";
        return new HelloResponse(message);
    }

    public record HelloResponse(String message) {}
}