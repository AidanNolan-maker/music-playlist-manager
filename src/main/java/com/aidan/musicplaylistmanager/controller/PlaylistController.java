package com.aidan.musicplaylistmanager.controller;

import com.aidan.musicplaylistmanager.dto.*;
import com.aidan.musicplaylistmanager.service.PlaylistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/playlists")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class PlaylistController {
    private final PlaylistService playlistService;

    @GetMapping
    public Page<PlaylistResponseDTO> getPlaylists(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Boolean favorite,
            @PageableDefault(size = 10, sort = "name") Pageable pageable) {
        return playlistService.getPlaylists(name, favorite, pageable);
    }

    @GetMapping("/{id}")
    public PlaylistResponseDTO getPlaylist(@PathVariable Long id) {
        return playlistService.getPlaylistById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PlaylistResponseDTO createPlaylist(@Valid @RequestBody PlaylistRequestDTO request) {
        return playlistService.createPlaylist(request);
    }

    @PutMapping("/{id}")
    public PlaylistResponseDTO updatePlaylist(@PathVariable Long id, @Valid @RequestBody PlaylistRequestDTO request) {
        return playlistService.updatePlaylist(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePlaylist(@PathVariable Long id) {
        playlistService.deletePlaylist(id);
    }
}
