package com.raphaelmb.events.repositories;

import com.raphaelmb.events.entities.Event;
import com.raphaelmb.events.entities.Subscription;
import com.raphaelmb.events.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubscriptionRepository extends JpaRepository<Subscription, Integer> {
    boolean existsByEventAndSubscriber(Event event, User subscriber);
}
