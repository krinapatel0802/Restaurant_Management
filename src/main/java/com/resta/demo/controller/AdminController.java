package com.resta.demo.controller;

import com.resta.demo.models.Chef;
import com.resta.demo.models.Menu;
import com.resta.demo.models.Order;
import com.resta.demo.models.User;
import com.resta.demo.repositores.ChefRepo;
import com.resta.demo.repositores.MenuRepo;
import com.resta.demo.repositores.OrderRepo;
import com.resta.demo.repositores.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    MenuRepo menuRepo;

    @Autowired
    OrderRepo orderRepo;

    @Autowired
    UserRepo userRepo;

    @Autowired
    ChefRepo chefRepo;


    @GetMapping("/menu")
    public List<Menu> getAllMenu() {
        return menuRepo.findAll();
    }

    @PostMapping("/menu")
    public Menu addMenuItem(@RequestBody Menu item) {
        return menuRepo.save(item);
    }

    @PutMapping("/menu/{id}")
    public Menu updateMenuItem(@PathVariable int id, @RequestBody Menu details) {
        Menu item = menuRepo.findById(id).orElseThrow(() -> new RuntimeException("Item not found"));
        item.setName(details.getName());
        item.setPrice(details.getPrice());
        item.setCategory(details.getCategory());
        item.setAvailable(details.isAvailable());
        return menuRepo.save(item);
    }

    @DeleteMapping("/menu/{id}")
    public void deleteMenuItem(@PathVariable int id) {
        menuRepo.deleteById(id);
    }

    @PatchMapping("/menu/{id}/toggle")
    public void toggleAvailability(@PathVariable int id) {
        Menu item = menuRepo.findById(id).orElseThrow(() -> new RuntimeException("Item not found"));
        item.setAvailable(!item.isAvailable());
        menuRepo.save(item);
    }


    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return orderRepo.findAllByOrderByTimestampDesc();
    }

    @PatchMapping("/orders/{id}/status")
    public void updateStatus(@PathVariable int id, @RequestParam String status) {
        Order order = orderRepo.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status.toUpperCase());
        orderRepo.save(order);
    }


    @GetMapping("/orders/stats")
    public Map<String, Object> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalOrders", orderRepo.count());
        stats.put("pendingOrders", orderRepo.countByStatus("PENDING"));
        return stats;
    }

    @PostMapping("/chefs/register")
    public String addChef(@RequestBody Chef chef) {
        chefRepo.save(chef);
        return "Chef added to chef table";
    }

    @GetMapping("/chefs")
    public List<Chef> getChefs() {
        return chefRepo.findAll();
    }

    @DeleteMapping("/chefs/{id}")
    public void deleteChef(@PathVariable int id) {
        chefRepo.deleteById(id);
    }
}