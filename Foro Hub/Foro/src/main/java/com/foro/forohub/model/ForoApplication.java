package com.foro.forohub.model;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;



@SpringBootApplication
@EntityScan("com.foro.forohub.model") // <- agrega esto
public class ForoApplication {
    public static void main(String[] args) {
        SpringApplication.run(ForoApplication.class, args);
    }
}
