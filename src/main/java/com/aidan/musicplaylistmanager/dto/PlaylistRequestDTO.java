package com.aidan.musicplaylistmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlaylistRequestDTO {
    @NotBlank
    private String name;

    private String description;

    @NotNull
    private Boolean favorite;
}
