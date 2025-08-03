package com.example.RestAPIdemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class RestAPIdemo {
    @GetMapping("/firstgetcall")
    public String getFirstGetCall(){
        return "Hello, you have made first get call";

    }

}
