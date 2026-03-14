package com.resta.demo.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     int id;
     String name;
     @Column(unique = true)
     String username;
     String email;
     String password;
}