package com.raphaelmb.events.services;

import com.raphaelmb.events.dtos.EventRequestDto;
import com.raphaelmb.events.dtos.EventResponseDto;
import com.raphaelmb.events.entities.Event;
import com.raphaelmb.events.exceptions.EventNotFoundException;
import com.raphaelmb.events.repositories.EventRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class EventService {
    private final EventRepository eventRepository;

    public EventResponseDto addNewEvent(EventRequestDto eventRequestDto) {
        var eventEntity = toEventEntity(eventRequestDto);
        var event = eventRepository.save(eventEntity);

        return toEventResponseDto(event);
    }

    public List<EventResponseDto> getAllEvents() {
        List<Event> events = eventRepository.findAll();

        return events.stream().map(this::toEventResponseDto).toList();
    }

    public EventResponseDto getByPrettyName(String prettyName) {
        var event = eventRepository.findByPrettyName(prettyName).orElseThrow(EventNotFoundException::new);

        return toEventResponseDto(event);
    }

    private String titleToPrettyName(String title) {
        return title.toLowerCase().replaceAll(" ", "-");
    }

    private Event toEventEntity(EventRequestDto eventDto) {
        return Event.builder()
                .title(eventDto.getTitle())
                .location(eventDto.getLocation())
                .prettyName(titleToPrettyName(eventDto.getTitle()))
                .price(eventDto.getPrice())
                .startDate(eventDto.getStartDate())
                .endDate(eventDto.getEndDate())
                .startTime(eventDto.getStartTime())
                .endTime(eventDto.getEndTime())
                .build();
    }

    private EventResponseDto toEventResponseDto(Event event) {
        return EventResponseDto.builder()
                .id(event.getId())
                .title(event.getTitle())
                .location(event.getLocation())
                .prettyName(event.getPrettyName())
                .price(event.getPrice())
                .startDate(event.getStartDate())
                .endDate(event.getEndDate())
                .startTime(event.getStartTime())
                .endTime(event.getEndTime())
                .build();
    }
}
