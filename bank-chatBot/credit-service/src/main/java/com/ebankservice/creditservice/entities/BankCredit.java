package com.ebankservice.creditservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.util.Date;

@Entity
@AllArgsConstructor @NoArgsConstructor @Getter @Setter @Builder
public class BankCredit {

    @Id
    private String id;
    private Date createdAt;
    private Double amount;
    private int duration;
    private Double tauxCredit;
    private long customerId;
    private Status status;
}
