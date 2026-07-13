package com.aidan.musicplaylistmanager.exception;

public class ArtistNotFoundException extends RuntimeException {
    public ArtistNotFoundException(Long id) {
        super("Artist with id " + id + " not found.");
    }
}
