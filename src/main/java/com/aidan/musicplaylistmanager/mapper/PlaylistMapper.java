package com.aidan.musicplaylistmanager.mapper;

import com.aidan.musicplaylistmanager.dto.PlaylistRequestDTO;
import com.aidan.musicplaylistmanager.dto.PlaylistResponseDTO;
import com.aidan.musicplaylistmanager.entity.Playlist;
import org.springframework.stereotype.Component;

@Component
public class PlaylistMapper implements EntityMapper<Playlist, PlaylistRequestDTO, PlaylistResponseDTO> {
    @Override
    public Playlist toEntity(PlaylistRequestDTO dto) {
        return Playlist.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .favorite(dto.getFavorite())
                .build();
    }

    @Override
    public PlaylistResponseDTO toDTO(Playlist playlist) {
        int totalDuration =
                playlist.getPlaylistSongs()
                        .stream()
                        .mapToInt(ps -> ps.getSong().getDuration())
                        .sum();

        return PlaylistResponseDTO.builder()
                .id(playlist.getId())
                .name(playlist.getName())
                .description(playlist.getDescription())
                .favorite(playlist.getFavorite())
                .songCount(playlist.getPlaylistSongs().size())
                .totalDuration(totalDuration)
                .createdAt(playlist.getCreatedAt())
                .updatedAt(playlist.getUpdatedAt())
                .build();
    }

    @Override
    public void updateEntity(Playlist playlist, PlaylistRequestDTO dto) {
        playlist.setName(dto.getName());
        playlist.setDescription(dto.getDescription());
        playlist.setFavorite(dto.getFavorite());
    }
}
