package com.example.musicplayer.service;

import com.example.musicplayer.model.Song;

import java.util.List;

public interface SongService {

    List<Song> findAll();

    Song findById(Long id);

    void save(Song song);

    void update(Song song);

    void delete(Long id);
}
