package com.ebankservice.creditservice.repository;

import com.ebankservice.creditservice.entities.BankCredit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CreditRepository extends JpaRepository<BankCredit, Long> {
    List<BankCredit> findByCustomerIdOrderByCreatedAtDesc(Long customerId);
}