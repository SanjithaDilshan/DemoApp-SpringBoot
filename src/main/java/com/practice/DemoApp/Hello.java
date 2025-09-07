package com.practice.DemoApp;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

    @RequestMapping("/")
    public String great(){
        return "Hello World, Welcome to Our Spring Boot Learning Course";
    }

}
