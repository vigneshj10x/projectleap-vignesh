package com.netflixtracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.netflixtracker")
public class NetflixTrackerApplication {
    public static void main(String[] args) {
        SpringApplication.run(NetflixTrackerApplication.class, args);
    }
}