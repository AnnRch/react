package com.example.guests.service;

import com.example.guests.requestdto.GuestRequestDTO;
import com.example.guests.responsedto.GuestResponseDTO;

import java.util.List;
import java.util.Map;

public interface GuestService {

    List<GuestResponseDTO> getAll();
    GuestResponseDTO getByEmail(String email);

    GuestResponseDTO createGuest(GuestRequestDTO guestRequestDTO);
    GuestResponseDTO updateGuestByEmail(String email, Map<String, Object> updates);
    void deleteGuestByEmail(String email);

}
