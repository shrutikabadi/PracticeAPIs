package com.sprint.practiceAPIs;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api")
public class PracticeController {

    @GetMapping("/jeevan")
    public String jeevan() {
        return "Hello Jeevan! Welcome to Spring Boot";
    }
}