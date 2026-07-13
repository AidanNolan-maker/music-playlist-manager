package com.aidan.musicplaylistmanager.service.impl;

import com.aidan.musicplaylistmanager.dto.AlbumRequestDTO;
import com.aidan.musicplaylistmanager.dto.AlbumResponseDTO;
import com.aidan.musicplaylistmanager.dto.AlbumResponseDTO;
import com.aidan.musicplaylistmanager.entity.Album;
import com.aidan.musicplaylistmanager.entity.Artist;
import com.aidan.musicplaylistmanager.entity.Genre;
import com.aidan.musicplaylistmanager.exception.AlbumNotFoundException;
import com.aidan.musicplaylistmanager.exception.ArtistNotFoundException;
import com.aidan.musicplaylistmanager.mapper.AlbumMapper;
import com.aidan.musicplaylistmanager.repository.AlbumRepository;
import com.aidan.musicplaylistmanager.repository.ArtistRepository;
import com.aidan.musicplaylistmanager.service.AlbumService;
import com.aidan.musicplaylistmanager.specification.AlbumSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AlbumServiceImpl implements AlbumService {
    private final AlbumRepository albumRepository;
    private final ArtistRepository artistRepository;
    private final AlbumMapper albumMapper;

    @Override
    public Page<AlbumResponseDTO> getAlbums(String title, Genre genre, Long artistId, Integer releasedAfter, Pageable pageable) {
        Specification<Album> specification =
                Specification.where(AlbumSpecification.titleContains(title))
                        .and(AlbumSpecification.hasGenre(genre))
                        .and(AlbumSpecification.hasArtist(artistId))
                        .and(AlbumSpecification.releasedAfter(releasedAfter));

        return albumRepository.findAll(specification, pageable).map(albumMapper::toDTO);
    }

    @Override
    public AlbumResponseDTO getAlbumById(Long id) {
        Album album = albumRepository.findById(id).orElseThrow(() -> new AlbumNotFoundException(id));

        return albumMapper.toDTO(album);
    }

    @Override
    public AlbumResponseDTO createAlbum(AlbumRequestDTO request) {
        Artist artist = artistRepository.findById(request.getArtistId()).orElseThrow(() -> new ArtistNotFoundException(request.getArtistId()));

        Album album = albumMapper.toEntity(request);

        album.setArtist(artist);

        Album savedAlbum = albumRepository.save(album);

        return albumMapper.toDTO(savedAlbum);
    }

    @Override
    public AlbumResponseDTO updateAlbum(Long id, AlbumRequestDTO request) {
        Album album = albumRepository.findById(id).orElseThrow(() -> new AlbumNotFoundException(id));

        Artist artist = artistRepository.findById(id).orElseThrow(() -> new ArtistNotFoundException(id));

        albumMapper.updateEntity(album, request);
        album.setArtist(artist);

        Album updatedAlbum = albumRepository.save(album);

        return albumMapper.toDTO(updatedAlbum);
    }

    @Override
    public void deleteAlbum(Long id) {
        Album album = albumRepository.findById(id).orElseThrow(() -> new AlbumNotFoundException(id));

        albumRepository.delete(album);
    }
}
