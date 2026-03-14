package com.resta.demo.repositores;

import com.resta.demo.models.Chef;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChefRepo extends JpaRepository<Chef, Integer> {
    Chef findByUsername(String username);
}
