package com.aidan.musicplaylistmanager.exception;

public class PlaylistNotFoundException extends RuntimeException {
    public PlaylistNotFoundException(Long id) {
        super("Playlist with id " + id + " was not found.");
    }
}
