package com.example.guests.service.impl;

import com.example.guests.mappers.GuestMapper;
import com.example.guests.model.Guest;
import com.example.guests.repo.GuestRepository;
import com.example.guests.requestdto.GuestRequestDTO;
import com.example.guests.responsedto.GuestResponseDTO;
import com.example.guests.service.GuestService;
import lombok.RequiredArgsConstructor;
import org.hibernate.annotations.SecondaryRow;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class GuestServiceImpl implements GuestService {

    private final GuestRepository guestRepository;
    private final GuestMapper guestMapper;

    @Override
    public List<GuestResponseDTO> getAll() {
        return guestRepository.findAll().stream()
                .map(guestMapper::GuestToGuestResponseDTO)
                .toList();
    }

    @Override
    public GuestResponseDTO getByEmail(String email) {
        if(email == null)
            return null;
        return guestMapper.GuestToGuestResponseDTO(guestRepository.findByEmail(email));
    }

    @Override
    public GuestResponseDTO createGuest(GuestRequestDTO guestRequestDTO) {
        Guest guest = guestRepository.findByEmail(guestRequestDTO.getEmail());
        if(guest == null){
            guest = Guest.builder()
                    .email(guestRequestDTO.getEmail())
                    .name(guestRequestDTO.getName())
                    .password(guestRequestDTO.getPassword())
                    .build();

            return guestMapper.GuestToGuestResponseDTO(guestRepository.save(guest));
        }
        return null;
    }

    @Override
    public GuestResponseDTO updateGuestByEmail(String email, Map<String, Object> updates) {
        Guest currentGuest = guestRepository.findByEmail(email);
        if(currentGuest != null){
            updates.forEach((key, value) -> {
                switch(key){
                    case "name" -> currentGuest.setName((String) value);
                    case "email" -> currentGuest.setEmail((String) value);
                    case "password" -> currentGuest.setPassword((String) value);
                    case "notes" -> currentGuest.setNotes((String) value);
                }
            });
            return guestMapper.GuestToGuestResponseDTO(guestRepository.save(currentGuest));
        }

        return null;
    }

    @Override
    public void deleteGuestByEmail(String email) {

        Guest currentGuest = guestRepository.findByEmail(email);

        if(currentGuest != null){
            guestRepository.deleteById(currentGuest.getId());
        }

    }
}
