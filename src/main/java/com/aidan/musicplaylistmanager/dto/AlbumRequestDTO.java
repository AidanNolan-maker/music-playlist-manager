package com.aidan.musicplaylistmanager.dto;

import com.aidan.musicplaylistmanager.entity.Genre;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlbumRequestDTO {
    @NotBlank
    private String title;

    @NotNull
    private Long artistId;

    @NotNull
    @Min(1877)
    @Max(2100)
    private Integer releaseYear;

    @NotNull
    private Genre genre;

    private String coverImageUrl;
}
