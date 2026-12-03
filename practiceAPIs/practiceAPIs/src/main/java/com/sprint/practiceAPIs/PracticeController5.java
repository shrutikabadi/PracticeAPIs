package com.sprint.practiceAPIs;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PracticeController5 {

    @GetMapping("/tanvi")
    public String tanvi(){
        return "<h1>Hello this is Tanvi !!!</h1>";
    }


}
