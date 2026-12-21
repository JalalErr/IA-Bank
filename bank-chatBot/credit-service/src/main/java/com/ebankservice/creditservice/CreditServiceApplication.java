package com.ebankservice.creditservice;

import com.ebankservice.creditservice.controller.CreditController;
import com.ebankservice.creditservice.entities.BankCredit;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.UUID;

@SpringBootApplication
public class CreditServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CreditServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandeLineRunner (CreditController creditController) {
        return args -> {
            for (int i = 1; i < 5; i++) {

            }
        };
    }

}
