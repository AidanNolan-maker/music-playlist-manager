package com.aidan.musicplaylistmanager.service;

import com.aidan.musicplaylistmanager.dto.PlaylistSongResponseDTO;

import java.util.List;

public interface PlaylistSongService {
    List<PlaylistSongResponseDTO> getSongs(Long playlistId);

    void addSong(Long playlistId, Long songId);

    void removeSong(Long playlistId, Long songId);

    void moveSong(Long playlistId, Long songId, Integer newPosition);
}
