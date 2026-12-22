package com.ebankservice.creditservice.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.Random;
import java.util.UUID;

@Entity
@AllArgsConstructor @NoArgsConstructor @Getter @Setter @Builder
public class BankCredit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date createdAt;
    private Double amount;
    private int duration;
    private Double tauxInteret;
    private Long customerId;
    @Enumerated(EnumType.STRING)
    private Status status;

}