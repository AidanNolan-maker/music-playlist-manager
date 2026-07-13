package com.aidan.musicplaylistmanager.specification;

import com.aidan.musicplaylistmanager.entity.Album;
import com.aidan.musicplaylistmanager.entity.Genre;
import org.springframework.data.jpa.domain.Specification;

public final class AlbumSpecification {
    private AlbumSpecification() {
    }

    public static Specification<Album> titleContains(String title) {
        return (root, query, cb) ->
                title == null || title.isBlank()
                         ? null
                         : cb.like(
                                 cb.lower(root.get("title")),
                                 "%" + title.toLowerCase() + "%");
    }

    public static Specification<Album> hasGenre(Genre genre) {
        return (root, query, cb) ->
                genre == null
                        ? null
                        : cb.equal(root.get("genre"), genre);
    }

    public static Specification<Album> hasArtist(Long artistId) {
        return (root, query, cb) ->
                artistId == null
                        ? null
                        : cb.equal(root.get("artist").get("id"), artistId);
    }

    public static Specification<Album> releasedAfter(Integer year) {
        return (root, query, cb) ->
                year == null
                        ? null
                        : cb.greaterThanOrEqualTo(root.get("releaseYear"), year);
    }
}
