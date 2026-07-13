package com.aidan.musicplaylistmanager.repository;

import com.aidan.musicplaylistmanager.entity.PlaylistSong;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface PlaylistSongRepository extends JpaRepository<PlaylistSong, Long> {
    List<PlaylistSong> findByPlaylistIdOrderByPosition(Long playlistId);
}
