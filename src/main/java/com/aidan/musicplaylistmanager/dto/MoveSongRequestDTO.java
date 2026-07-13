package com.aidan.musicplaylistmanager.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MoveSongRequestDTO {
    @NotNull
    @Min(1)
    private Integer position;
}
