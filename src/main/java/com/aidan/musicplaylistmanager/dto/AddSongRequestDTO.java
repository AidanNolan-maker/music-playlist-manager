package com.aidan.musicplaylistmanager.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddSongRequestDTO {
    @NotNull
    private Long songId;
}
