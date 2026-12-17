package com.shivam.controller;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class PracticeController {

//    private final Logger log = LoggerFactory.getLogger(PracticeController.class);

    @Value("${data.instance}")
    private String instance;

    @GetMapping
    public ResponseEntity<String> get() {
        log.info("Practice API called. Instance: {}", instance);
        return new ResponseEntity<>(instance, HttpStatus.OK);
    }
}
