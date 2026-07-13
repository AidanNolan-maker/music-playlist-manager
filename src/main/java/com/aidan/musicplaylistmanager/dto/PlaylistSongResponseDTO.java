package com.aidan.musicplaylistmanager.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlaylistSongResponseDTO {
    private Long id;

    private Integer position;

    private Long songId;

    private String title;

    private String artist;

    private String album;

    private Integer duration;

    private Integer trackNumber;
}
