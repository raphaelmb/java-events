package com.raphaelmb.events.repositories;

import com.raphaelmb.events.dtos.SubscriptionRankingItem;
import com.raphaelmb.events.entities.Event;
import com.raphaelmb.events.entities.Subscription;
import com.raphaelmb.events.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SubscriptionRepository extends JpaRepository<Subscription, Integer> {
    boolean existsByEventAndSubscriber(Event event, User subscriber);

    @Query(value = """
           SELECT COUNT(subscription_number) AS quantity, indication_user_id, user_name
           FROM tbl_subscription
           INNER JOIN tbl_user
           ON tbl_subscription.indication_user_id = tbl_user.user_id
           WHERE indication_user_id IS NOT NULL AND event_id = :eventId
           GROUP BY indication_user_id
           ORDER BY quantity DESC
           LIMIT :limit
           """, nativeQuery = true)
    List<SubscriptionRankingItem> generateRanking(@Param("eventId") Integer eventId, @Param("limit") Integer limit);
}
