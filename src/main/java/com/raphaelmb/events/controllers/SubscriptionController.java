package com.raphaelmb.events.controllers;

import com.raphaelmb.events.dtos.SubscriptionRankingByUser;
import com.raphaelmb.events.dtos.SubscriptionRankingItem;
import com.raphaelmb.events.dtos.SubscriptionRequestDto;
import com.raphaelmb.events.dtos.SubscriptionResponseDto;
import com.raphaelmb.events.services.SubscriptionService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subscription")
@AllArgsConstructor
public class SubscriptionController {
    private final SubscriptionService subscriptionService;

    @PostMapping("/{prettyName}")
    public ResponseEntity<SubscriptionResponseDto> createNewSubscriptionWithoutReferral(
            @PathVariable String prettyName,
            @Valid @RequestBody SubscriptionRequestDto subscriptionRequestDto
            ) {
        var result = subscriptionService.createSubscriptionWithoutReferral(subscriptionRequestDto, prettyName);

        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @PostMapping("/{prettyName}/referrals/{referrerId}")
    public ResponseEntity<SubscriptionResponseDto> createNewSubscriptionFromReferral(
            @PathVariable String prettyName,
            @Valid @RequestBody SubscriptionRequestDto subscriptionRequestDto,
            @Positive @PathVariable Integer referrerId
    ) {
        var result = subscriptionService.createSubscriptionWithReferral(subscriptionRequestDto, prettyName, referrerId);

        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @GetMapping("/{prettyName}/ranking")
    public ResponseEntity<List<SubscriptionRankingItem>> getCompleteRanking(@PathVariable String eventPrettyName) {
        var result = subscriptionService.getCompleteRanking(eventPrettyName);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{prettyName}/ranking/{userId}")
    public ResponseEntity<SubscriptionRankingByUser> getCompleteRanking(
            @PathVariable String eventPrettyName,
            @Positive @PathVariable Integer userId
            ) {
        var result = subscriptionService.getRankingByUser(eventPrettyName, userId);
        return ResponseEntity.ok(result);
    }

}
