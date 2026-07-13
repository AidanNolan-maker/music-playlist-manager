package com.aidan.musicplaylistmanager.controller;

import com.aidan.musicplaylistmanager.dto.AlbumRequestDTO;
import com.aidan.musicplaylistmanager.dto.AlbumResponseDTO;
import com.aidan.musicplaylistmanager.entity.Genre;
import com.aidan.musicplaylistmanager.service.AlbumService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/albums")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AlbumController {
    private final AlbumService albumService;

    @GetMapping
    public Page<AlbumResponseDTO> getAlbums(@RequestParam(required = false) String title,
                                            @RequestParam(required = false) Genre genre,
                                            @RequestParam(required = false) Long artistId,
                                            @RequestParam(required = false) Integer releasedAfter,
                                            @PageableDefault(size = 10, sort = "title") Pageable pageable) {
        return albumService.getAlbums(title, genre, artistId, releasedAfter, pageable);
    }

    @GetMapping("/{id}")
    public AlbumResponseDTO getAlbumById(@PathVariable Long id) {
        return albumService.getAlbumById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AlbumResponseDTO createAlbum(@Valid @RequestBody AlbumRequestDTO request) {
        return albumService.createAlbum(request);
    }

    @PutMapping("/{id}")
    public AlbumResponseDTO updateAlbum(@PathVariable Long id, @Valid @RequestBody AlbumRequestDTO request) {
        return albumService.updateAlbum(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAlbum(@PathVariable Long id) {
        albumService.deleteAlbum(id);
    }
}
