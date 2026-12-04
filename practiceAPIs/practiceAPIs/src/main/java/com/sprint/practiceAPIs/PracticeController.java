package com.sprint.practiceAPIs;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PracticeController {

    @GetMapping("/shruti")
    public String shruti(){
        return "<h1>Hello this is Shruti !!!</h1>";
    }


    @GetMapping("/mayuri")
    public String mayuri(){
        return "<h1>Hello this is Mayuri !!!</h1>";
    }

    @GetMapping("/tanvi")
    public String tanvi(){
        return "<h1>Hello this is Tanvi !!!</h1>";
    }


}
