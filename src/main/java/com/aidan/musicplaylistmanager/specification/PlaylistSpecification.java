package com.aidan.musicplaylistmanager.specification;

import com.aidan.musicplaylistmanager.entity.Playlist;
import org.springframework.data.jpa.domain.Specification;

public final class PlaylistSpecification {
    private PlaylistSpecification() {
    }

    public static Specification<Playlist> nameContains(String name) {
        return (root, query, cb) ->
                name == null || name.isBlank()
                        ? null
                        : cb.like(
                                cb.lower(root.get("name")),
                                "%" + name.toLowerCase() + "%");
    }

    public static Specification<Playlist> isFavorite(Boolean favorite) {
        return (root, query, cb) ->
                favorite == null
                        ? null
                        : cb.equal(root.get("favorite"), favorite);
    }
}
