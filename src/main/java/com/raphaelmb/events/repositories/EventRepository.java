package com.raphaelmb.events.repositories;

import com.raphaelmb.events.entities.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EventRepository extends JpaRepository<Event, Integer> {
    Optional<Event> findByPrettyName(String prettyName);
}
