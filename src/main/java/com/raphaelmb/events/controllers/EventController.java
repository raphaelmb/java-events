package com.raphaelmb.events.controllers;

import com.raphaelmb.events.dtos.EventRequestDto;
import com.raphaelmb.events.dtos.EventResponseDto;
import com.raphaelmb.events.services.EventService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
@AllArgsConstructor
public class EventController {
    private final EventService eventService;

    @PostMapping
    public ResponseEntity<EventResponseDto> createEvent(@Valid @RequestBody EventRequestDto eventRequestDto) {
        var result = eventService.addNewEvent(eventRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @GetMapping
    public ResponseEntity<List<EventResponseDto>> getAllEvents() {
        var result = eventService.getAllEvents();

        return ResponseEntity.ok().body(result);
    }

    @GetMapping("/{prettyName}")
    public ResponseEntity<EventResponseDto> getByPrettyName(@PathVariable String prettyName) {
        var result = eventService.getByPrettyName(prettyName);

        return ResponseEntity.ok().body(result);
    }
}
