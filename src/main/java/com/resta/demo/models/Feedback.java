package com.resta.demo.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     int id;
     String customerName;
     int rating;
     @Column(columnDefinition = "TEXT")
     String reviewText;
     LocalDateTime timestamp = LocalDateTime.now();
}