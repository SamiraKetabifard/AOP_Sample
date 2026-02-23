package com.example.aop_sample.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/mult/{a}/{b}")
    public Long multiply(@PathVariable("a") Long a,
                         @PathVariable("b") Long b) {
        if (b==0) {
            throw new RuntimeException("number cant be zero");
        }
        return a*b;
    }
}
