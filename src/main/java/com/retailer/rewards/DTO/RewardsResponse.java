package com.retailer.rewards.DTO;

import lombok.*;

import java.time.Month;
import java.util.Map;

@Data
public class RewardsResponse {
    private Long userId;
    private Map<Month, Integer> monthlyPoints;
    private int totalPoints;

    public RewardsResponse(Long userId, Map<Month, Integer> monthlyPoints, int totalPoints) {
        this.userId = userId;
        this.monthlyPoints = monthlyPoints;
        this.totalPoints = totalPoints;
    }
    public RewardsResponse(){
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Map<Month, Integer> getMonthlyPoints() {
        return monthlyPoints;
    }

    public void setMonthlyPoints(Map<Month, Integer> monthlyPoints) {
        this.monthlyPoints = monthlyPoints;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public void setTotalPoints(int totalPoints) {
        this.totalPoints = totalPoints;
    }
}
