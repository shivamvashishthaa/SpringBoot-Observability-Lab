package com.shivam.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PracticeController {
    @Value("${data.instance}")
    private String instance;

    @GetMapping
    public ResponseEntity<java.lang.String> get() {
        return new ResponseEntity<>(instance, HttpStatus.OK);
    }
}
