package com.aidan.musicplaylistmanager.service;

import com.aidan.musicplaylistmanager.dto.SongRequestDTO;
import com.aidan.musicplaylistmanager.dto.SongResponseDTO;
import com.aidan.musicplaylistmanager.entity.Genre;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface SongService {
    Page<SongResponseDTO> getSongs(String title, Genre genre, Boolean favorite, Pageable pageable);

    SongResponseDTO getSongById(Long id);

    SongResponseDTO createSong(SongRequestDTO request);

    SongResponseDTO updateSong(Long id, SongRequestDTO request);

    void deleteSong(Long id);
}
