package com.example.day2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Home {
    @GetMapping()
    public String home(){
        return "index";
    }
    @GetMapping("/name")
    public String name(){
        return "name";
    }
    @GetMapping("/college")
    public String college(){
        return "college";
    }
    @GetMapping("/course")
    public String course(){
        return "course";
    }
}
