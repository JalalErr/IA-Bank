package com.ebankservice.creditservice;

import com.ebankservice.creditservice.entities.BankCredit;
import com.ebankservice.creditservice.service.CreditService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableFeignClients
public class CreditServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CreditServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CreditService creditService) {
        return args -> {
            for (long i = 1; i <= 3; i++) {
                double amount = 5000 + Math.random() * 145000;
                int durationMonths = 12 * (1 + (int) (Math.random() * 5));

                creditService.create(BankCredit.builder()
                        .customerId(i)
                        .amount(amount)
                        .duration(durationMonths)
                        .build());
            }
        };
    }
}