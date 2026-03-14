package com.resta.demo.repositores;


import com.resta.demo.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepo extends JpaRepository<Order,Integer> {
    List<Order> findByCustomerIdOrderByTimestampDesc(String customerId);
    List<Order> findAllByOrderByTimestampDesc();

    @Query("SELECT COUNT(o) FROM Order o WHERE o.status = 'PENDING'")
    int countPendingOrders();
    @Query("SELECT COUNT(o) FROM Order o WHERE o.status = 'PLACED'")
    int countPlacedOrders();

    Object countByStatus(String pending);

}
