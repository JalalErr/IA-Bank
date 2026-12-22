package com.ebankservice.creditservice.controller;

import com.ebankservice.creditservice.entities.BankCredit;
import com.ebankservice.creditservice.entities.Status;
import com.ebankservice.creditservice.service.CreditService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/credits")
@RequiredArgsConstructor
public class CreditController {

    private final CreditService creditService;

    @PostMapping
    public BankCredit create(@RequestBody BankCredit request) {
        return creditService.create(request);
    }

    @GetMapping("/customer/{customerId}")
    public List<BankCredit> byCustomer(@PathVariable Long customerId) {
        return creditService.getByCustomer(customerId);
    }

    @GetMapping
    public List<BankCredit> all() {
        return creditService.getAll();
    }

    @PostMapping("/{id}/accept")
    public BankCredit accept(@PathVariable Long id) {
        return creditService.decide(id, Status.ACCEPTEE);
    }

    @PostMapping("/{id}/refuse")
    public BankCredit refuse(@PathVariable Long id) {
        return creditService.decide(id, Status.REFUSEE);
    }
}