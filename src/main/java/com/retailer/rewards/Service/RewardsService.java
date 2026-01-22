package com.retailer.rewards.Service;

import com.retailer.rewards.DTO.RewardsResponse;
import com.retailer.rewards.Entity.Orders;
import com.retailer.rewards.Entity.User;
import com.retailer.rewards.Exceptions.UserNotFoundException;
import com.retailer.rewards.Repository.OrdersRepository;
import com.retailer.rewards.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Month;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RewardsService {
    @Autowired
    private final OrdersRepository ordersRepository;
    @Autowired
    private final UserRepository userRepository;

    public RewardsService(OrdersRepository ordersRepository, UserRepository userRepository) {
        this.ordersRepository = ordersRepository;
        this.userRepository = userRepository;
    }

    public RewardsResponse calculateRewards(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        List<Orders> orders = ordersRepository.findByUser(user);

        Map<Month, Integer> monthlyMap = orders.stream().collect(Collectors.groupingBy(
                t -> t.getDate().getMonth(),
                Collectors.summingInt(t -> calculatePoints(t.getPrice()))
        ));

        int total = monthlyMap.values().stream().mapToInt(Integer::intValue).sum();

        return new RewardsResponse(userId, monthlyMap, total);
    }

    private int calculatePoints(Long amount) {
        int points = 0;
        if (amount > 100) {
            points += (amount - 100) * 2;
            points += 50;
        } else if (amount > 50) {
            points += amount - 50;
        }
        return points;
    }
}
