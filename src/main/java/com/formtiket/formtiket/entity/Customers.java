package com.formtiket.formtiket.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customers {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String customerId;

    private String name;

    @Column(unique = true)
    private String email;

    private String password;

    private String noHp;
}
