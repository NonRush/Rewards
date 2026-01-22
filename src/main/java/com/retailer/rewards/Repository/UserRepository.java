package com.retailer.rewards.Repository;

import com.retailer.rewards.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
