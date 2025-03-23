package com.chadda.firstProject;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SayHiController {
    @GetMapping("/hi")
    public String getHi(){
        return "Hi!";
    }
}
