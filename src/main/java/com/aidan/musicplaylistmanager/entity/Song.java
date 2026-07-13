package com.aidan.musicplaylistmanager.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "songs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Song extends BaseEntity {
    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private Integer duration;

    @Column(nullable = false)
    private Integer trackNumber;

    @Min(1)
    @Max(5)
    private Integer rating;

    @Column(nullable = false)
    @Builder.Default
    private Integer playCount = 0;

    @Column(nullable = false)
    @Builder.Default
    private Boolean favorite = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "album_id")
    private Album album;

    @OneToMany(mappedBy = "song", cascade = CascadeType.ALL)
    @Builder.Default
    private List<PlaylistSong> playlistSongs = new ArrayList<>();
}
