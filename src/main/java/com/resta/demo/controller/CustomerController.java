package com.resta.demo.controller;

import com.resta.demo.models.Feedback;
import com.resta.demo.models.Menu;
import com.resta.demo.models.Order;
import com.resta.demo.repositores.FeedbackRepo;
import com.resta.demo.repositores.MenuRepo;
import com.resta.demo.repositores.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    MenuRepo menuRepo;

    @Autowired
    OrderRepo orderRepo;

    @Autowired
    FeedbackRepo feedbackRepo;

    @GetMapping("/menu/available")
    public List<Menu> getAvailableMenu() {
        return menuRepo.findAll();
    }

    @PostMapping("/orders")
    public ResponseEntity<Order> placeOrder(@RequestBody Order order) {
        order.setTimestamp(LocalDateTime.now());
        order.setStatus("PENDING");
        Order savedOrder = orderRepo.save(order);
        return ResponseEntity.ok(savedOrder);
    }

    @GetMapping("/orders/customer/{customerId}")
    public List<Order> getMyOrders(@PathVariable String customerId) {
        return orderRepo.findByCustomerIdOrderByTimestampDesc(customerId);
    }
    @GetMapping("/feedbacks")
    public List<Feedback> getAllFeedbacks() {
        return feedbackRepo.findAll();
    }
    @PostMapping("/feedbacks")
    public ResponseEntity<Feedback> submitFeedback(@RequestBody Feedback feedback) {
        feedback.setTimestamp(LocalDateTime.now());
        Feedback savedFeedback = feedbackRepo.save(feedback);
        return ResponseEntity.ok(savedFeedback);
    }
    @DeleteMapping("/feedbacks/{id}")
    public ResponseEntity<?> deleteFeedback(@PathVariable int id) {
        return feedbackRepo.findById(id).map(feedback -> {
            feedbackRepo.delete(feedback);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}