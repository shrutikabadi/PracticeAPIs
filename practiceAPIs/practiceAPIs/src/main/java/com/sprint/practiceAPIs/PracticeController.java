package com.sprint.practiceAPIs;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PracticeController {

    @GetMapping("/shruti")
    public String shruti(){
        return "<h1>Hello this is Shruti !!!</h1>";
    }

    @GetMapping("/Aravind")
    public String aravind(){
        return "<h1>Hello this is Aravind !!! what about you </h1>";
    }

}
