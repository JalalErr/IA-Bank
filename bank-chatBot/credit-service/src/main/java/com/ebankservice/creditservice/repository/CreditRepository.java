package com.ebankservice.creditservice.repository;

import com.ebankservice.creditservice.entities.BankCredit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreditRepository extends JpaRepository<BankCredit, String> {
}
