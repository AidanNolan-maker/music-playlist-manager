package com.aidan.musicplaylistmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class MusicPlaylistManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(MusicPlaylistManagerApplication.class, args);
    }

}
