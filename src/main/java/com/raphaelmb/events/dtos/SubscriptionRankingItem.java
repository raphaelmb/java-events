package com.raphaelmb.events.dtos;

import lombok.Data;

@Data
public class SubscriptionRankingItem {
    private Long count;
    private Integer userId;
    private String name;
}
