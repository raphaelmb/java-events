package com.raphaelmb.events.services;

import com.raphaelmb.events.dtos.SubscriptionRequestDto;
import com.raphaelmb.events.dtos.SubscriptionResponseDto;
import com.raphaelmb.events.entities.Event;
import com.raphaelmb.events.entities.Subscription;
import com.raphaelmb.events.entities.User;
import com.raphaelmb.events.exceptions.*;
import com.raphaelmb.events.repositories.EventRepository;
import com.raphaelmb.events.repositories.SubscriptionRepository;
import com.raphaelmb.events.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class SubscriptionService {
    private final SubscriptionRepository subscriptionRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    @Transactional
    public SubscriptionResponseDto createSubscriptionWithoutReferral(SubscriptionRequestDto subscriptionRequestDto, String prettyName) {
        User subscriber = findOrCreateUser(subscriptionRequestDto);
        return createSubscription(prettyName, subscriber, null);
    }

    @Transactional
    public SubscriptionResponseDto createSubscriptionWithReferral(SubscriptionRequestDto subscriptionRequestDto, String prettyName, Integer referrerId) {
        User referrer = userRepository.findById(referrerId).orElseThrow(UserNotFoundException::new);
        User subscriber = findOrCreateUser(subscriptionRequestDto);
        return createSubscription(prettyName, subscriber, referrer);
    }

    private SubscriptionResponseDto createSubscription(String prettyName, User subscriber, User referrer) {
        Event event = eventRepository.findByPrettyName(prettyName).orElseThrow(EventNotFoundException::new);

        if (subscriptionRepository.existsByEventAndSubscriber(event, subscriber)) throw new SubscriptionAlreadyExistsException();

        if (referrer != null && referrer.getId().equals(subscriber.getId())) throw new SelfReferralNotAllowedException();

        Subscription subscription = Subscription.builder()
                .subscriber(subscriber)
                .event(event)
                .indication(referrer)
                .build();

        var result = subscriptionRepository.save(subscription);
        return toSubscriptionResponseDto(result);
    }

    private User findOrCreateUser(SubscriptionRequestDto subscriptionRequestDto) {
        return userRepository.findByEmail(subscriptionRequestDto.getEmail()).orElseGet(() -> userRepository.save(
                User.builder()
                        .email(subscriptionRequestDto.getEmail())
                        .name(subscriptionRequestDto.getName())
                        .build()
        ));
    }

    private SubscriptionResponseDto toSubscriptionResponseDto(Subscription subscription) {
        return SubscriptionResponseDto.builder()
                .subscriptionNumber(subscription.getSubscriptionNumber())
                .designation(buildDesignationUrl(subscription))
                .build();
    }

    private String buildDesignationUrl(Subscription subscription) {
        String baseUrl = "http://codeevent.com/subscription";
        return String.format("%s/%s/%d",
                baseUrl,
                subscription.getEvent().getPrettyName(),
                subscription.getSubscriber().getId()
        );
    }
}
