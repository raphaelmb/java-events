package com.raphaelmb.events.controllers;

import com.raphaelmb.events.dtos.SubscriptionRequestDto;
import com.raphaelmb.events.dtos.SubscriptionResponseDto;
import com.raphaelmb.events.services.SubscriptionService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/subscription")
@AllArgsConstructor
public class SubscriptionController {
    private final SubscriptionService subscriptionService;

    @PostMapping({"/{prettyName}", "/{prettyName}/{userId}"})
    public ResponseEntity<SubscriptionResponseDto> createNewSubscription(
            @PathVariable String prettyName,
            @Valid @RequestBody SubscriptionRequestDto subscriptionRequestDto,
            @Positive @PathVariable(required = false) Integer userId
            ) {
        var result = subscriptionService.createSubscription(subscriptionRequestDto, prettyName, userId);

        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }
}
