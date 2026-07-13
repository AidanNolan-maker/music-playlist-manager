package com.aidan.musicplaylistmanager.service.impl;

import com.aidan.musicplaylistmanager.dto.ArtistRequestDTO;
import com.aidan.musicplaylistmanager.dto.ArtistResponseDTO;
import com.aidan.musicplaylistmanager.entity.Artist;
import com.aidan.musicplaylistmanager.exception.ArtistNotFoundException;
import com.aidan.musicplaylistmanager.mapper.ArtistMapper;
import com.aidan.musicplaylistmanager.repository.ArtistRepository;
import com.aidan.musicplaylistmanager.service.ArtistService;
import com.aidan.musicplaylistmanager.specification.ArtistSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ArtistServiceImpl implements ArtistService {
    private final ArtistRepository artistRepository;
    private final ArtistMapper artistMapper;

    @Override
    public Page<ArtistResponseDTO> getArtists(String name, String country, Pageable pageable) {
        Specification<Artist> specification =
                Specification.where(ArtistSpecification.nameContains(name))
                .and(ArtistSpecification.countryEquals(country));

        return artistRepository.findAll(specification, pageable).map(artistMapper::toDTO);
    }

    @Override
    public ArtistResponseDTO getArtistById(Long id) {
        Artist artist = artistRepository.findById(id).orElseThrow(() -> new ArtistNotFoundException(id));

        return artistMapper.toDTO(artist);
    }

    @Override
    public ArtistResponseDTO createArtist(ArtistRequestDTO request) {
        Artist artist = artistMapper.toEntity(request);

        Artist savedArtist = artistRepository.save(artist);

        return artistMapper.toDTO(savedArtist);
    }

    @Override
    public ArtistResponseDTO updateArtist(Long id, ArtistRequestDTO request) {
        Artist artist = artistRepository.findById(id).orElseThrow(() -> new ArtistNotFoundException(id));

        artistMapper.updateEntity(artist, request);

        Artist updatedArtist = artistRepository.save(artist);

        return artistMapper.toDTO(updatedArtist);
    }

    @Override
    public void deleteArtist(Long id) {
        Artist artist = artistRepository.findById(id).orElseThrow(() -> new ArtistNotFoundException(id));

        artistRepository.delete(artist);
    }
}
