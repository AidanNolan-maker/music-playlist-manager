package com.aidan.musicplaylistmanager.service.impl;

import com.aidan.musicplaylistmanager.dto.PlaylistSongResponseDTO;
import com.aidan.musicplaylistmanager.entity.Playlist;
import com.aidan.musicplaylistmanager.entity.PlaylistSong;
import com.aidan.musicplaylistmanager.entity.Song;
import com.aidan.musicplaylistmanager.exception.PlaylistNotFoundException;
import com.aidan.musicplaylistmanager.exception.SongNotFoundException;
import com.aidan.musicplaylistmanager.mapper.PlaylistSongMapper;
import com.aidan.musicplaylistmanager.repository.PlaylistRepository;
import com.aidan.musicplaylistmanager.repository.PlaylistSongRepository;
import com.aidan.musicplaylistmanager.repository.SongRepository;
import com.aidan.musicplaylistmanager.service.PlaylistSongService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PlaylistSongServiceImpl implements PlaylistSongService {
    private final PlaylistRepository playlistRepository;
    private final SongRepository songRepository;
    private final PlaylistSongRepository playlistSongRepository;
    private final PlaylistSongMapper mapper;

    @Override
    public List<PlaylistSongResponseDTO> getSongs(Long playlistId) {
        return playlistSongRepository
                .findByPlaylistIdOrderByPosition(playlistId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Override
    public void addSong(Long playlistId, Long songId) {
        Playlist playlist =
                playlistRepository.findById(playlistId).orElseThrow(() -> new PlaylistNotFoundException(playlistId));

        Song song = songRepository.findById(songId).orElseThrow(() -> new SongNotFoundException(songId));

        int nextPosition = playlistSongRepository.findByPlaylistIdOrderByPosition(playlistId).size() + 1;

        PlaylistSong playlistSong =
                PlaylistSong.builder()
                        .playlist(playlist)
                        .song(song)
                        .position(nextPosition)
                        .build();

        playlistSongRepository.save(playlistSong);
    }

    @Override
    public void removeSong(Long playlistId, Long playlistSongId) {
        PlaylistSong playlistSong = playlistSongRepository.findById(playlistSongId).orElseThrow();

        playlistSongRepository.delete(playlistSong);

        normalizePositions(playlistId);
    }

    @Override
    public void moveSong(Long playlistId, Long playlistSongId, Integer newPosition) {
        List<PlaylistSong> songs =
                playlistSongRepository.findByPlaylistIdOrderByPosition(playlistId);

        PlaylistSong moving =
                playlistSongRepository.findById(playlistSongId).orElseThrow();

        songs.remove(moving);

        newPosition = Math.max(1, Math.min(newPosition, songs.size() + 1));

        songs.add(newPosition - 1, moving);

        for (int i = 0; i < songs.size(); i++) {
            songs.get(i).setPosition(i + 1);
        }

        playlistSongRepository.saveAll(songs);
    }

    private void normalizePositions(Long playlistId) {
        List<PlaylistSong> songs =
                playlistSongRepository.findByPlaylistIdOrderByPosition(playlistId);

        for (int i = 0; i < songs.size(); i++) {
            songs.get(i).setPosition(i + 1);
        }

        playlistSongRepository.saveAll(songs);
    }
}
