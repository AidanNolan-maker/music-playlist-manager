package com.aidan.musicplaylistmanager.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArtistResponseDTO {
    private Long id;

    private String name;

    private String country;

    private String biography;

    private Integer debutYear;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
