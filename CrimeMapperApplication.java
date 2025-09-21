package com.crimemapper;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CrimeMapperApplication {
    public static void main(String[] args) {
        SpringApplication.run(CrimeMapperApplication.class, args);
    }
}
