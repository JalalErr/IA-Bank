package com.ebankservice.creditservice.model;

import lombok.*;

@AllArgsConstructor @NoArgsConstructor @Getter @Setter @Builder
public class Customer {

    private Long id;
    private String name;
    private String email;
}
