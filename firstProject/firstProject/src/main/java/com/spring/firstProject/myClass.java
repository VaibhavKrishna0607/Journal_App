package com.spring.firstProject;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@Component
 class MyClassComponent {
    private int num;
}
public class myClass {
    @GetMapping("hi")
    public String hello(){
        return "hello";
    }
}
