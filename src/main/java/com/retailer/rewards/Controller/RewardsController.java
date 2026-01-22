package com.retailer.rewards.Controller;

import com.retailer.rewards.DTO.RewardsResponse;
import com.retailer.rewards.Service.RewardsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rewards")
public class RewardsController {
    @Autowired
    private final RewardsService rewardsService;

    public RewardsController(RewardsService rewardsService) {
        this.rewardsService = rewardsService;
    }

    @GetMapping("/{userId}")
    public RewardsResponse getRewards(@PathVariable Long userId) {
        return rewardsService.calculateRewards(userId);
    }
}
