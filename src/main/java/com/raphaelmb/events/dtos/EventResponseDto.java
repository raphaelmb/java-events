package com.raphaelmb.events.dtos;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Builder
@Data
public class EventResponseDto {
    private Integer id;

    private String title;

    private String prettyName;

    private String location;

    private Double price;

    private LocalDate startDate;

    private LocalDate endDate;

    private LocalTime startTime;

    private LocalTime endTime;
}
