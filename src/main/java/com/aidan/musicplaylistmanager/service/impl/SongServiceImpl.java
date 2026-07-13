package com.aidan.musicplaylistmanager.service.impl;

import com.aidan.musicplaylistmanager.dto.SongRequestDTO;
import com.aidan.musicplaylistmanager.dto.SongResponseDTO;
import com.aidan.musicplaylistmanager.entity.Artist;
import com.aidan.musicplaylistmanager.entity.Genre;
import com.aidan.musicplaylistmanager.entity.Song;
import com.aidan.musicplaylistmanager.entity.Album;
import com.aidan.musicplaylistmanager.exception.AlbumNotFoundException;
import com.aidan.musicplaylistmanager.exception.SongNotFoundException;
import com.aidan.musicplaylistmanager.mapper.SongMapper;
import com.aidan.musicplaylistmanager.repository.AlbumRepository;
import com.aidan.musicplaylistmanager.repository.SongRepository;
import com.aidan.musicplaylistmanager.service.SongService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.data.jpa.domain.Specification;
import com.aidan.musicplaylistmanager.specification.SongSpecification;

@Service
@RequiredArgsConstructor
public class SongServiceImpl implements SongService {
    private final SongRepository songRepository;
    private final SongMapper songMapper;
    private final AlbumRepository albumRepository;

    @Override
    public Page<SongResponseDTO> getSongs(String title, Genre genre, Boolean favorite, Pageable pageable) {
        Specification<Song> specification =
                Specification.where(SongSpecification.titleContains(title))
                        .and(SongSpecification.hasAlbumGenre(genre))
                        .and(SongSpecification.isFavorite(favorite));

        return songRepository.findAll(specification, pageable).map(songMapper::toDTO);
    }

    @Override
    public SongResponseDTO getSongById(Long id) {
        Song song = songRepository.findById(id)
                .orElseThrow(() -> new SongNotFoundException(id));

        return songMapper.toDTO(song);
    }

    @Override
    public SongResponseDTO createSong(SongRequestDTO request) {
        Album album = albumRepository.findById(request.getAlbumId())
                .orElseThrow(() -> new AlbumNotFoundException(request.getAlbumId()));

        Song song = songMapper.toEntity(request);

        song.setAlbum(album);

        Song savedSong = songRepository.save(song);

        return songMapper.toDTO(savedSong);
    }

    @Override
    public SongResponseDTO updateSong(Long id, SongRequestDTO request) {
        Song song = songRepository.findById(id)
                .orElseThrow(() -> new SongNotFoundException(id));

        Album album = albumRepository.findById(request.getAlbumId())
                        .orElseThrow(() -> new AlbumNotFoundException(request.getAlbumId()));

        songMapper.updateEntity(song, request);

        song.setAlbum(album);

        Song updatedSong = songRepository.save(song);

        return songMapper.toDTO(updatedSong);
    }

    @Override
    public void deleteSong(Long id) {
        Song song = songRepository.findById(id)
                .orElseThrow(() -> new SongNotFoundException(id));

        songRepository.delete(song);
    }

}
