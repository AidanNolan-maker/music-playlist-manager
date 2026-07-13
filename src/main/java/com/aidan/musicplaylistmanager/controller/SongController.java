package com.aidan.musicplaylistmanager.controller;

import com.aidan.musicplaylistmanager.dto.SongRequestDTO;
import com.aidan.musicplaylistmanager.dto.SongResponseDTO;
import com.aidan.musicplaylistmanager.entity.Genre;
import com.aidan.musicplaylistmanager.service.SongService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/songs")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class SongController {
    private final SongService songService;

    @GetMapping
    public Page<SongResponseDTO> getSongs(@RequestParam(required = false) String title,
                                          @RequestParam(required = false) Genre genre,
                                          @RequestParam(required = false) Boolean favorite,
                                          @PageableDefault(size = 10, sort = "title") Pageable pageable) {
        return songService.getSongs(title, genre, favorite, pageable);
    }
    @GetMapping("/{id}")
    public SongResponseDTO getSongById(@PathVariable Long id) {
        return songService.getSongById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SongResponseDTO createSong(@Valid @RequestBody SongRequestDTO request) {
        return songService.createSong(request);
    }

    @PutMapping("/{id}")
    public SongResponseDTO updateSong(@PathVariable Long id, @Valid @RequestBody SongRequestDTO request) {
        return songService.updateSong(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSong(@PathVariable Long id) {
        songService.deleteSong(id);
    }
}
