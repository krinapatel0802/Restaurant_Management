package com.resta.demo.controller;

import com.resta.demo.dto.LoginDto;
import com.resta.demo.models.Chef;
import com.resta.demo.models.Customer;
import com.resta.demo.models.User;
import com.resta.demo.repositores.ChefRepo;
import com.resta.demo.repositores.CustomerRepo;
import com.resta.demo.repositores.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    UserRepo userRepo;

    @Autowired
    CustomerRepo customerRepo;

    @Autowired
    ChefRepo chefRepo;

    @PostMapping("/register")
    public String register(@RequestBody Map<String, String> data) {
        // 1. Safety check for missing role
        if (data.get("role") == null) {
            return "Error: Role is required";
        }

        String role = data.get("role").toUpperCase();
        String username = data.get("username");
        String email = data.get("email");

        // 2. Global check: Ensure username isn't taken in ANY table
        if (userRepo.findByUsername(username) != null ||
                chefRepo.findByUsername(username) != null ||
                customerRepo.findByUsername(username) != null) {
            return "Error: Username already exists!";
        }

        // 3. Process based on validated role
        if (role.equals("ADMIN")) {
            User admin = new User();
            admin.setName(data.get("name"));
            admin.setUsername(username);
            admin.setEmail(email);
            admin.setPassword(data.get("password"));
            admin.setRole("ADMIN");
            userRepo.save(admin);
            return "Admin Registered Successfully";
        }
        else if (role.equals("CHEF")) {
            Chef chef = new Chef();
            chef.setName(data.get("name"));
            chef.setUsername(username);
            chef.setEmail(email);
            chef.setPassword(data.get("password"));
            chefRepo.save(chef);
            return "Chef Registered Successfully";
        }
        else if (role.equals("CUSTOMER")) {
            Customer customer = new Customer();
            customer.setName(data.get("name"));
            customer.setUsername(username);
            customer.setEmail(email);
            customer.setPassword(data.get("password"));
            customerRepo.save(customer);
            return "Customer Registered Successfully";
        }
        else {
            return "Error: Invalid Role Provided";
        }
    }


    @PostMapping("/login")
    public String login(@RequestBody LoginDto u) {
        String role = u.getRole().toUpperCase();

        if (role.equals("CUSTOMER")) {
            Customer customer = customerRepo.findByUsername(u.getUsername());
            if (customer == null) return "User Not Found";
            if (!u.getPassword().equals(customer.getPassword())) return "Password Incorrect";
            return String.valueOf(customer.getId());
        }
        else if (role.equals("CHEF")) {
            Chef chef = chefRepo.findByUsername(u.getUsername());
            if (chef == null) return "User Not Found";
            if (!u.getPassword().equals(chef.getPassword())) return "Password Incorrect";
            return String.valueOf(chef.getId());
        }
        else if (role.equals("ADMIN")) {
            User admin = userRepo.findByUsername(u.getUsername());
            if (admin == null) return "User Not Found";
            if (!u.getPassword().equals(admin.getPassword())) return "Password Incorrect";
            if (!u.getRole().equalsIgnoreCase(admin.getRole())) return "Role Incorrect";
            return String.valueOf(admin.getId());
        }

        return "Role Incorrect";
    }

    @GetMapping
    public java.util.List<User> getAllUsers() {
        return userRepo.findAll();
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        userRepo.deleteById((int) id);
        return "User Deleted";
    }

    @PostMapping("/customer/register")
    public String registerCustomer(@RequestBody Customer customer) {
        customerRepo.save(customer);
        return "Customer Registered";
    }

}