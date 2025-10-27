package com.raphaelmb.events.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SubscriptionRankingByUser {
    private SubscriptionRankingItem subscriptionRankingItem;
    private Integer rankingPosition;
}
