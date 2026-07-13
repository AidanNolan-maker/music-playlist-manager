package com.aidan.musicplaylistmanager.dto;

import com.aidan.musicplaylistmanager.entity.Genre;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SongResponseDTO {
    private Long id;

    private String title;

    private Integer duration;

    private Integer trackNumber;

    private Genre albumGenre;

    private Integer albumReleaseYear;

    private Integer rating;

    private Integer playCount;

    private Boolean favorite;

    private Long albumId;
    private String albumTitle;

    private Long artistId;
    private String artistName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
