package com.aidan.musicplaylistmanager.mapper;

import com.aidan.musicplaylistmanager.dto.ArtistRequestDTO;
import com.aidan.musicplaylistmanager.dto.ArtistResponseDTO;
import com.aidan.musicplaylistmanager.entity.Artist;
import org.springframework.stereotype.Component;

@Component
public class ArtistMapper implements EntityMapper<Artist, ArtistRequestDTO, ArtistResponseDTO> {
    @Override
    public Artist toEntity(ArtistRequestDTO dto) {
        return Artist.builder()
                .name(dto.getName())
                .country(dto.getCountry())
                .biography(dto.getBiography())
                .debutYear(dto.getDebutYear())
                .build();
    }

    @Override
    public ArtistResponseDTO toDTO(Artist artist) {
        return ArtistResponseDTO.builder()
                .id(artist.getId())
                .createdAt(artist.getCreatedAt())
                .updatedAt(artist.getUpdatedAt())
                .name(artist.getName())
                .country(artist.getCountry())
                .biography(artist.getBiography())
                .debutYear(artist.getDebutYear())
                .build();
    }

    @Override
    public void updateEntity(Artist artist, ArtistRequestDTO dto) {
        artist.setName(dto.getName());
        artist.setCountry(dto.getCountry());
        artist.setBiography(dto.getBiography());
        artist.setDebutYear(dto.getDebutYear());
    }
}
