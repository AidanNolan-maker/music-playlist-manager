package com.aidan.musicplaylistmanager.service.impl;

import com.aidan.musicplaylistmanager.dto.PlaylistRequestDTO;
import com.aidan.musicplaylistmanager.dto.PlaylistResponseDTO;
import com.aidan.musicplaylistmanager.entity.Playlist;
import com.aidan.musicplaylistmanager.exception.PlaylistNotFoundException;
import com.aidan.musicplaylistmanager.mapper.PlaylistMapper;
import com.aidan.musicplaylistmanager.repository.PlaylistRepository;
import com.aidan.musicplaylistmanager.service.PlaylistService;
import com.aidan.musicplaylistmanager.specification.PlaylistSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PlaylistServiceImpl implements PlaylistService {
    private final PlaylistRepository playlistRepository;
    private final PlaylistMapper playlistMapper;

    @Override
    public Page<PlaylistResponseDTO> getPlaylists(String name, Boolean favorite, Pageable pageable) {
        Specification<Playlist> specification =
                Specification.where(
                        PlaylistSpecification.nameContains(name))
                        .and(
                         PlaylistSpecification.isFavorite(favorite));

        return playlistRepository.findAll(specification, pageable).map(playlistMapper::toDTO);
    }

    @Override
    public PlaylistResponseDTO getPlaylistById(Long id) {
        Playlist playlist =
                playlistRepository.findById(id).orElseThrow(() -> new PlaylistNotFoundException(id));

        return playlistMapper.toDTO(playlist);
    }

    @Override
    public PlaylistResponseDTO createPlaylist(PlaylistRequestDTO request) {
        Playlist playlist = playlistMapper.toEntity(request);

        Playlist saved = playlistRepository.save(playlist);

        return playlistMapper.toDTO(saved);
    }

    @Override
    public PlaylistResponseDTO updatePlaylist(Long id, PlaylistRequestDTO request) {
        Playlist playlist = playlistRepository.findById(id).orElseThrow(() -> new PlaylistNotFoundException(id));

        playlistMapper.updateEntity(playlist, request);

        Playlist updated = playlistRepository.save(playlist);

        return playlistMapper.toDTO(updated);
    }

    @Override
    public void deletePlaylist(Long id) {
        Playlist playlist =
                playlistRepository.findById(id).orElseThrow(() -> new PlaylistNotFoundException(id));

        playlistRepository.delete(playlist);
    }
}
