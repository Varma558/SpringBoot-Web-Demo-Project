package com.example.SampleWebProject.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//@Controller
@RestController
public class HomeController {
    @RequestMapping("/")
//    @ResponseBody
    public String greet(){
        return "welcome Ben10";
    }
    @RequestMapping("/about")
    public String about(){
        return "learing";
    }
}
