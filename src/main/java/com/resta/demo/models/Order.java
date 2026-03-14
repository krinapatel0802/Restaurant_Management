package com.resta.demo.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "restaurant_orders")
public class Order {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
      int id;
      String customerId;
      String customerName;
      String address;
      Double total;
      String status;
      String paymentMethod;
      LocalDateTime timestamp = LocalDateTime.now();

     @OneToMany(cascade = CascadeType.ALL)
     @JoinColumn(name = "order_id")
      List<OrderItem> items;
}
