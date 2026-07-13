package com.aidan.musicplaylistmanager.specification;

import com.aidan.musicplaylistmanager.entity.Genre;
import com.aidan.musicplaylistmanager.entity.Song;
import org.springframework.data.jpa.domain.Specification;

public class SongSpecification {
    public static Specification<Song> titleContains(String title) {
        return (root, query, cb) ->
                title == null || title.isBlank()
                    ? null
                    : cb.like(cb.lower(root.get("title")),
                        "%" + title.toLowerCase() + "%");
    }

    public static Specification<Song> hasAlbumGenre(Genre genre) {
        return (root, query, cb) ->
                genre == null
                        ? null
                        : cb.equal(root.get("album").get("genre"), genre);
    }

    public static Specification<Song> isFavorite(Boolean favorite) {
        return (root, query, cb) ->
                favorite == null
                        ? null
                        : cb.equal(root.get("favorite"), favorite);
    }

    private SongSpecification() {
    }
}
