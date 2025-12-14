package com.example.InterviewOS.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
public class HomeController {

    @RequestMapping("/")
    private String greet(){
        return "Welcome to Telusko";
    }

    @RequestMapping("/About")
    public String Baout(@RequestParam String hello){
        return "Boot"+hello;
    }


}
