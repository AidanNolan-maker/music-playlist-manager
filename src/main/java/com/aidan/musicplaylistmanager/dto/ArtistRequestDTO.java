package com.aidan.musicplaylistmanager.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArtistRequestDTO {
    @NotBlank
    private String name;

    @NotBlank
    private String country;

    private String biography;

    @Min(1800)
    @Max(2100)
    private Integer debutYear;
}
