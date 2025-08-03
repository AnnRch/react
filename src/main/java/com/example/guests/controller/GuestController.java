package com.example.guests.controller;

import com.example.guests.model.Guest;
import com.example.guests.requestdto.GuestRequestDTO;
import com.example.guests.responsedto.GuestResponseDTO;
import com.example.guests.service.GuestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/guests")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class GuestController {

    private final GuestService guestService;

    @GetMapping
    public List<GuestResponseDTO> getAll() {
        return guestService.getAll();
    }

    @PostMapping("/create")
    public GuestResponseDTO createGuest(@RequestBody GuestRequestDTO guestRequestDTO) {
        return guestService.createGuest(guestRequestDTO);
    }

    @PatchMapping("/update/{email:.+}")
    public GuestResponseDTO updateGuest(
            @PathVariable("email") String email,
            @RequestBody Map<String, Object> updates
    ) {
        return guestService.updateGuestByEmail(email, updates);
    }

    @DeleteMapping("/delete/{email:.+}")
    public ResponseEntity<String> deleteByEmail(@PathVariable("email") String email) {
        guestService.deleteGuestByEmail(email);
        return guestService.getByEmail(email) != null
                ? ResponseEntity.status(HttpStatus.BAD_REQUEST).body("error")
                : ResponseEntity.status(HttpStatus.NO_CONTENT).body("deleted successfully");
    }
}
