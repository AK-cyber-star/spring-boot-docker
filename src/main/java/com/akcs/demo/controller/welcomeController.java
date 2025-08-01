package com.akcs.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("${api.prefix}/welcome")
public class welcomeController {


    @GetMapping
    public ResponseEntity<String> welcome() {
        return ResponseEntity.status(HttpStatus.OK)
                .body("Hello, welcome to our world!");
    }

}
