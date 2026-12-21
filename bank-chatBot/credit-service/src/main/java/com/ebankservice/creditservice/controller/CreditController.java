package com.ebankservice.creditservice.controller;

import com.ebankservice.creditservice.entities.BankCredit;
import com.ebankservice.creditservice.repository.CreditRepository;
import org.springframework.beans.factory.annotation.Autowire;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.UUID;

@RestController()
public class CreditController {

    @Autowired
    private CreditRepository creditRepository;

    @PostMapping("credit")
    public BankCredit saveCredit(@RequestBody BankCredit bankCredit){
        try {
            bankCredit.setId(UUID.randomUUID().toString());
            bankCredit.setAmount(bankCredit.getAmount());
            bankCredit.setCreatedAt(new Date());
            bankCredit.setDuration(bankCredit.getDuration());
            return creditRepository.save(bankCredit);
        }catch (Exception e) {
            throw new RuntimeException();
        }
    }
}
