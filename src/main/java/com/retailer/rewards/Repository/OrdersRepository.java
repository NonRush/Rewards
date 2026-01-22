package com.retailer.rewards.Repository;

import com.retailer.rewards.Entity.Orders;
import com.retailer.rewards.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrdersRepository extends JpaRepository<Orders, Long> {
    List<Orders> findByUser(User user);
}
