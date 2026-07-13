package com.aidan.musicplaylistmanager.service;

import com.aidan.musicplaylistmanager.dto.AlbumRequestDTO;
import com.aidan.musicplaylistmanager.dto.AlbumResponseDTO;
import com.aidan.musicplaylistmanager.entity.Genre;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AlbumService {
    Page<AlbumResponseDTO> getAlbums(String title, Genre genre, Long artistId, Integer releasedAfter, Pageable pageable);

    AlbumResponseDTO getAlbumById(Long id);

    AlbumResponseDTO createAlbum(AlbumRequestDTO request);

    AlbumResponseDTO updateAlbum(Long id, AlbumRequestDTO request);

    void deleteAlbum(Long id);
}
