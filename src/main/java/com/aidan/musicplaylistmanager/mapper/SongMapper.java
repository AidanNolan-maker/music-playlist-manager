package com.aidan.musicplaylistmanager.mapper;

import com.aidan.musicplaylistmanager.dto.SongRequestDTO;
import com.aidan.musicplaylistmanager.dto.SongResponseDTO;
import com.aidan.musicplaylistmanager.entity.Song;
import org.springframework.stereotype.Component;

@Component
public class SongMapper implements EntityMapper<Song, SongRequestDTO, SongResponseDTO> {
    @Override
    public Song toEntity(SongRequestDTO dto) {
        return Song.builder()
                .title(dto.getTitle())
                .duration(dto.getDuration())
                .trackNumber(dto.getTrackNumber())
                .rating(dto.getRating())
                .favorite(Boolean.TRUE.equals(dto.getFavorite()))
                .playCount(0)
                .build();

    }

    @Override
    public SongResponseDTO toDTO(Song song) {
        return SongResponseDTO.builder()
                .id(song.getId())
                .createdAt(song.getCreatedAt())
                .updatedAt(song.getUpdatedAt())
                .title(song.getTitle())
                .albumId(song.getAlbum().getId())
                .albumTitle(song.getAlbum().getTitle())
                .artistId(song.getAlbum().getArtist().getId())
                .artistName(song.getAlbum().getArtist().getName())
                .duration(song.getDuration())
                .trackNumber(song.getTrackNumber())
                .albumGenre(song.getAlbum().getGenre())
                .albumReleaseYear(song.getAlbum().getReleaseYear())
                .rating(song.getRating())
                .playCount(song.getPlayCount())
                .favorite(song.getFavorite())
                .build();
    }

    @Override
    public void updateEntity(Song song, SongRequestDTO dto) {
        song.setTitle(dto.getTitle());
        song.setDuration(dto.getDuration());
        song.setTrackNumber(dto.getTrackNumber());
        song.setRating(dto.getRating());
        song.setFavorite(dto.getFavorite());
    }
}
