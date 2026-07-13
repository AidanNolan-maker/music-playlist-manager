package com.aidan.musicplaylistmanager.controller;

import com.aidan.musicplaylistmanager.dto.ArtistRequestDTO;
import com.aidan.musicplaylistmanager.dto.ArtistResponseDTO;
import com.aidan.musicplaylistmanager.service.ArtistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/artists")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ArtistController {
    private final ArtistService artistService;

    @GetMapping
    public Page<ArtistResponseDTO> getArtists(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String country,
            @PageableDefault(size = 10, sort = "name") Pageable pageable) {
        return artistService.getArtists(name, country, pageable);
    }

    @GetMapping("/{id}")
    public ArtistResponseDTO getArtistById(@PathVariable long id) {
        return artistService.getArtistById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ArtistResponseDTO createArtist(@Valid @RequestBody ArtistRequestDTO request) {
        return artistService.createArtist(request);
    }

    @PutMapping("/{id}")
    public ArtistResponseDTO  updateArtist(@PathVariable long id, @Valid @RequestBody ArtistRequestDTO request) {
        return artistService.updateArtist(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteArtist(@PathVariable Long id) {
        artistService.deleteArtist(id);
    }
}
