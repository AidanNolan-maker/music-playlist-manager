package com.aidan.musicplaylistmanager.mapper;

import com.aidan.musicplaylistmanager.dto.AlbumRequestDTO;
import com.aidan.musicplaylistmanager.dto.AlbumResponseDTO;
import com.aidan.musicplaylistmanager.entity.Album;
import org.springframework.stereotype.Component;

@Component
public class AlbumMapper implements EntityMapper<Album, AlbumRequestDTO, AlbumResponseDTO> {
    @Override
    public Album toEntity(AlbumRequestDTO dto) {
        return Album.builder()
                .title(dto.getTitle())
                .releaseYear(dto.getReleaseYear())
                .genre(dto.getGenre())
                .coverImageUrl(dto.getCoverImageUrl())
                .build();
    }

    @Override
    public AlbumResponseDTO toDTO(Album album) {
        return AlbumResponseDTO.builder()
                .id(album.getId())
                .title(album.getTitle())
                .artistId(album.getArtist().getId())
                .artistName(album.getArtist().getName())
                .releaseYear(album.getReleaseYear())
                .genre(album.getGenre())
                .coverImageUrl(album.getCoverImageUrl())
                .createdAt(album.getCreatedAt())
                .updatedAt(album.getUpdatedAt())
                .build();
    }

    @Override
    public void updateEntity(Album album, AlbumRequestDTO dto) {
        album.setTitle(dto.getTitle());
        album.setReleaseYear(dto.getReleaseYear());
        album.setGenre(dto.getGenre());
        album.setCoverImageUrl(dto.getCoverImageUrl());
    }
}
