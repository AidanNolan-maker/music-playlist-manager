package com.aidan.musicplaylistmanager.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "artists")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Artist extends BaseEntity {
    @Column(nullable = false)
    private String name;

    private String country;

    @Column(length = 2000)
    private String biography;

    private Integer debutYear;

    @OneToMany(mappedBy = "artist", cascade = CascadeType.ALL)
    @Builder.Default
    private List<Album> albums = new ArrayList<>();
}
