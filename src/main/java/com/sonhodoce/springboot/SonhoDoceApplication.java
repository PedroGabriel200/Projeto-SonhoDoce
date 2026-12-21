package com.sonhodoce.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.sonhodoce")
public class SonhoDoceApplication {
    public static void main(String[] args) {
        SpringApplication.run(SonhoDoceApplication.class, args);
    }
}
