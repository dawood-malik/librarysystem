package com.commonservice.librarysystem.controller;

import static com.commonservice.librarysystem.util.AppConstants.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class Example{

    @GetMapping(PING)
    public String ping(){
        return "pong";
    }
}