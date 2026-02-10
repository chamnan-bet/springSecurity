package com.example.IMS.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;


@RestController
@Slf4j
public class HomeController {
    

    @GetMapping("/home")
    public String index(){
        log.info("controller");
        return "Hello World!!";
    }
}
