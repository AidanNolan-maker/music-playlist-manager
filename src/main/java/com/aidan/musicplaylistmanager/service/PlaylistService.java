package com.aidan.musicplaylistmanager.service;

import com.aidan.musicplaylistmanager.dto.PlaylistRequestDTO;
import com.aidan.musicplaylistmanager.dto.PlaylistResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PlaylistService {
    Page<PlaylistResponseDTO> getPlaylists(String name, Boolean favorite, Pageable pageable);

    PlaylistResponseDTO getPlaylistById(Long id);

    PlaylistResponseDTO createPlaylist(PlaylistRequestDTO request);

    PlaylistResponseDTO updatePlaylist(Long id, PlaylistRequestDTO request);

    void deletePlaylist(Long id);
}
