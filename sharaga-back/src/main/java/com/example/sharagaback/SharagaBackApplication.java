package com.example.sharagaback;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class SharagaBackApplication {

    public static void main(String[] args) {
        SpringApplication.run(SharagaBackApplication.class, args);
    }

    @GetMapping("/")
    public String hello() {
        return "This is sharaga.com";
    }

}
