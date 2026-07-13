package com.aidan.musicplaylistmanager.exception;

public class SongNotFoundException extends RuntimeException {
    public SongNotFoundException(Long id) {
        super("Song with id " + id + " was not found.");
    }
}
