package com.aidan.musicplaylistmanager.mapper;

public interface EntityMapper<E, RequestDTO, ResponseDTO> {
    E toEntity(RequestDTO dto);

    ResponseDTO toDTO(E entity);

    void updateEntity(E entity, RequestDTO dto);
}
