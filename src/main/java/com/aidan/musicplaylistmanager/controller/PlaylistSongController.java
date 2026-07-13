package com.aidan.musicplaylistmanager.controller;

import com.aidan.musicplaylistmanager.dto.MoveSongRequestDTO;
import com.aidan.musicplaylistmanager.dto.PlaylistSongResponseDTO;
import com.aidan.musicplaylistmanager.service.PlaylistSongService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/playlists/{playlistId}/songs")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class PlaylistSongController {
    private final PlaylistSongService playlistSongService;

    @GetMapping
    public List<PlaylistSongResponseDTO> getSongs(@PathVariable Long playlistId) {
        return playlistSongService.getSongs(playlistId);
    }

    @PostMapping("/{songId}")
    public void addSong(@PathVariable Long playlistId, @PathVariable Long songId) {
        playlistSongService.addSong(playlistId, songId);
    }

    @DeleteMapping("/{songId}")
    public void removeSong(@PathVariable Long playlistId, @PathVariable Long songId) {
        playlistSongService.removeSong(playlistId, songId);
    }

    @PutMapping("/{songId}/position")
    public void moveSong(@PathVariable Long playlistId, @PathVariable Long songId, @RequestBody MoveSongRequestDTO request) {
        playlistSongService.moveSong(playlistId, songId, request.getPosition());
    }
}
