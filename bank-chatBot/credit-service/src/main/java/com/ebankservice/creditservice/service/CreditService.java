package com.ebankservice.creditservice.service;

import com.ebankservice.creditservice.entities.BankCredit;
import com.ebankservice.creditservice.entities.Status;
import com.ebankservice.creditservice.feign.CustomerClient;
import com.ebankservice.creditservice.model.Customer;
import com.ebankservice.creditservice.repository.CreditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CreditService {

    private final CreditRepository creditRepository;
    private final CustomerClient customerClient;
    private BankCredit bankCredit;

    public BankCredit create(BankCredit bankCredit) {
        Customer customer = customerClient.getCustomerById(bankCredit.getCustomerId());
        if (customer == null || "Not Available".equals(customer.getName())) {
            throw new RuntimeException("Client introuvable ou customer-service indisponible");
        }
        bankCredit.setId(null);
        if (bankCredit.getStatus() == null) {
            double r = Math.random();
            if (r < 0.34) {
                bankCredit.setStatus(Status.EN_ATTENTE);
            } else if (r < 0.67) {
                bankCredit.setStatus(Status.ACCEPTEE);
            } else {
                bankCredit.setStatus(Status.REFUSEE);
            }
        }
        //bankCredit.setStatus(Status.EN_ATTENTE);
        return creditRepository.save(bankCredit);
    }

    public List<BankCredit> getByCustomer(Long customerId) {
        return creditRepository.findByCustomerIdOrderByCreatedAtDesc(customerId);
    }

    public List<BankCredit> getAll() {
        return creditRepository.findAll();
    }

    public BankCredit decide(Long id, Status decision) {
        BankCredit req = creditRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));

        if (req.getStatus() != Status.EN_ATTENTE) {
            throw new IllegalStateException("Demande déjà traitée");
        }

        req.setStatus(decision);
        return creditRepository.save(req);
    }
}