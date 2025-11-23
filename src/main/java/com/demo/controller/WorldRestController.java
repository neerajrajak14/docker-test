package com.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WorldRestController {

    @GetMapping("/message")
public  String getMessage(){
    return "Hello World";
}


}
