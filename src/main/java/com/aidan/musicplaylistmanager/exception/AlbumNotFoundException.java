package com.aidan.musicplaylistmanager.exception;

public class AlbumNotFoundException extends RuntimeException {
    public AlbumNotFoundException(Long id) {
        super("Album with id " + id + " was not found.");
    }
}
