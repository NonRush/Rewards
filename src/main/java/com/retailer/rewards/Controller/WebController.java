package com.retailer.rewards.Controller;

import com.retailer.rewards.DTO.RewardsResponse;
import com.retailer.rewards.Exceptions.UserNotFoundException;
import com.retailer.rewards.Service.RewardsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WebController {

    @Autowired
    private RewardsService rewardsService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/search")
    public String search(@RequestParam("userId") Long userId, Model model) {
        try {
            RewardsResponse response = rewardsService.calculateRewards(userId);
            model.addAttribute("rewards", response);
        } catch (UserNotFoundException e) {
            model.addAttribute("error", "Error: User ID " + userId + " not found.");
        }
        return "index";
    }
}
