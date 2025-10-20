package com.raphaelmb.events.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserRequestDto {
    @NotNull
    private String name;

    @NotNull
    @Email
    private String email;
}
