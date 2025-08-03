package com.example.guests.requestdto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class GuestRequestDTO {

    private String name;
    private String email;
    private String password;

}
