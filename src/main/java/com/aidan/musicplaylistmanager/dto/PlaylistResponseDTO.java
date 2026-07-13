package com.aidan.musicplaylistmanager.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlaylistResponseDTO {
    private Long id;

    private String name;

    private String description;

    private Boolean favorite;

    private Integer songCount;

    private Integer totalDuration;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
