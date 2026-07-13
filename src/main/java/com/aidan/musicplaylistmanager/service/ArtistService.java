package com.aidan.musicplaylistmanager.service;

import com.aidan.musicplaylistmanager.dto.ArtistRequestDTO;
import com.aidan.musicplaylistmanager.dto.ArtistResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ArtistService {
    Page<ArtistResponseDTO> getArtists(String name, String country, Pageable pageable);

    ArtistResponseDTO getArtistById(Long id);

    ArtistResponseDTO createArtist(ArtistRequestDTO dto);

    ArtistResponseDTO updateArtist(Long id, ArtistRequestDTO dto);

    void deleteArtist(Long id);
}
