package com.resta.demo.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table
@Data
public class Chef {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String name;
    String username;
    String email;
    String password;

}