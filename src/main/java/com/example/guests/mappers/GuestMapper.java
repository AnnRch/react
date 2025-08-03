package com.example.guests.mappers;

import com.example.guests.model.Guest;
import com.example.guests.repo.GuestRepository;
import com.example.guests.requestdto.GuestRequestDTO;
import com.example.guests.responsedto.GuestResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
public  class GuestMapper {

    private final GuestRepository guestRepository;

    public GuestResponseDTO GuestToGuestResponseDTO(Guest guest){
        return GuestResponseDTO.builder()
                .name(guest.getName())
                .email(guest.getEmail())
                .id(guest.getId())
                .notes(guest.getNotes())
                .build();
    }

    public Guest GuestResponseDTOToGuest(GuestResponseDTO guestResponseDTO){
        return guestRepository.findById(guestResponseDTO.getId()).orElse(null);
    }

    public Guest GuestRequestDTOToGuest(GuestRequestDTO guestRequestDTO){
           return guestRepository.findByEmail(guestRequestDTO.getEmail());
    }

    public GuestRequestDTO GuestToGuestRequestDTO(Guest guest){
        return GuestRequestDTO.builder()
                .password(guest.getPassword())
                .name(guest.getName())
                .email(guest.getEmail())
                .build();
    }
}
