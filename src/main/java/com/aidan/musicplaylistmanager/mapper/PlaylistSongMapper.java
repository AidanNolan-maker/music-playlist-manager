package com.aidan.musicplaylistmanager.mapper;

import com.aidan.musicplaylistmanager.dto.PlaylistSongResponseDTO;
import com.aidan.musicplaylistmanager.entity.PlaylistSong;
import org.springframework.stereotype.Component;

@Component
public class PlaylistSongMapper {
    public PlaylistSongResponseDTO toDTO(PlaylistSong playlistSong) {
        return PlaylistSongResponseDTO.builder()
                .id(playlistSong.getId())
                .position(playlistSong.getPosition())
                .songId(playlistSong.getSong().getId())
                .title(playlistSong.getSong().getTitle())
                .artist(
                        playlistSong.getSong()
                                .getAlbum()
                                .getArtist()
                                .getName())
                .album(
                        playlistSong.getSong()
                                .getAlbum()
                                .getTitle())
                .duration(
                        playlistSong.getSong()
                                .getDuration())
                .trackNumber(
                        playlistSong.getSong()
                                .getTrackNumber())
                .build();
    }
}
