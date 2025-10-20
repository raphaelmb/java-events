package com.raphaelmb.events.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SubscriptionResponseDto {
    private Integer subscriptionNumber;
    private String designation;
}
