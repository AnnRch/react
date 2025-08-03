package com.example.guests.responsedto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class GuestResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String notes;
}
