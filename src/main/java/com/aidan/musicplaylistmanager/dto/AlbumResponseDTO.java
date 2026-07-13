package com.aidan.musicplaylistmanager.dto;

import com.aidan.musicplaylistmanager.entity.Genre;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlbumResponseDTO {
    private Long id;

    private String title;

    private Long artistId;

    private String artistName;

    private Integer releaseYear;

    private Genre genre;

    private String coverImageUrl;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
