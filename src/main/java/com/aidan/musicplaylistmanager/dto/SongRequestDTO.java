package com.aidan.musicplaylistmanager.dto;

import com.aidan.musicplaylistmanager.entity.Genre;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SongRequestDTO {
    @NotBlank
    private String title;

    @NotNull
    private Long albumId;

    @NotNull
    @Min(1)
    private Integer duration;

    @NotNull
    @Min(1)
    private Integer trackNumber;

    @NotNull
    @Min(1)
    @Max(5)
    private Integer rating;

    @NotNull
    private Boolean favorite;
}
