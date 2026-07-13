package com.aidan.musicplaylistmanager.specification;

import com.aidan.musicplaylistmanager.entity.Artist;
import org.springframework.data.jpa.domain.Specification;

public final class ArtistSpecification {
    private ArtistSpecification() {
    }

    public static Specification<Artist> nameContains(String name) {
        return (root, query, cb) ->
                name == null || name.isBlank()
                        ? null
                        : cb.like(
                                cb.lower(root.get("name")),
                                "%" + name.toLowerCase() + "%");
    }

    public static Specification<Artist> countryEquals(String country) {
        return (root, query, cb) ->
                country == null || country.isBlank()
                        ? null
                        : cb.equal(
                          cb.lower(root.get("country")),
                          country.toLowerCase());
    }
}
