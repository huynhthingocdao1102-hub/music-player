package com.example.musicplayer.service;

import com.example.musicplayer.model.Song;
import com.example.musicplayer.repository.SongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SongServiceImpl implements SongService {

    @Autowired
    private SongRepository repository;

    // ===== GET ALL =====
    @Override
    public List<Song> findAll() {
        return repository.findAll();
    }

    // ===== GET BY ID =====
    @Override
    public Song findById(Long id) {

        if (id == null || id <= 0) {
            throw new RuntimeException("ID bài hát không hợp lệ");
        }

        Song song = repository.findById(id);

        if (song == null) {
            throw new RuntimeException("Không tìm thấy bài hát");
        }

        return song;
    }

    // ===== SAVE =====
    @Override
    public void save(Song song) {

        validateSong(song);

        List<Song> songs = repository.findAll();

        boolean exists = songs.stream()
                .filter(s -> s.getTitle() != null && s.getArtist() != null)
                .anyMatch(s ->
                        s.getTitle().trim().equalsIgnoreCase(song.getTitle().trim())
                                && s.getArtist().trim().equalsIgnoreCase(song.getArtist().trim())
                );

        if (exists) {
            throw new RuntimeException("Bài hát đã tồn tại");
        }

        repository.save(song);
    }

    // ===== UPDATE (FIX LỖI DETACHED ENTITY) =====
    @Override
    public void update(Song song) {

        if (song == null) {
            throw new RuntimeException("Dữ liệu không hợp lệ");
        }

        if (song.getId() == null || song.getId() <= 0) {
            throw new RuntimeException("ID bài hát không hợp lệ");
        }

        Song oldSong = repository.findById(song.getId());

        if (oldSong == null) {
            throw new RuntimeException("Không tìm thấy bài hát để cập nhật");
        }

        validateSong(song);

        // ✔ CHỈ UPDATE FIELD, KHÔNG SAVE OBJECT MỚI
        oldSong.setTitle(song.getTitle());
        oldSong.setArtist(song.getArtist());
        oldSong.setGenre(song.getGenre());
        oldSong.setLyric(song.getLyric());
        oldSong.setFilePath(song.getFilePath());
        oldSong.setImagePath(song.getImagePath());

        repository.save(oldSong);
    }

    // ===== DELETE =====
    @Override
    public void delete(Long id) {

        if (id == null || id <= 0) {
            throw new RuntimeException("ID bài hát không hợp lệ");
        }

        Song song = repository.findById(id);

        if (song == null) {
            throw new RuntimeException("Bài hát không tồn tại");
        }

        repository.delete(id);
    }

    // ===== VALIDATE =====
    private void validateSong(Song song) {

        if (song == null) {
            throw new RuntimeException("Dữ liệu bài hát không hợp lệ");
        }

        if (song.getTitle() == null || song.getTitle().trim().isEmpty()) {
            throw new RuntimeException("Tên bài hát không được để trống");
        }

        if (song.getArtist() == null || song.getArtist().trim().isEmpty()) {
            throw new RuntimeException("Tên ca sĩ không được để trống");
        }

        if (song.getGenre() == null || song.getGenre().trim().isEmpty()) {
            throw new RuntimeException("Thể loại không được để trống");
        }

        if (song.getTitle().trim().length() > 100) {
            throw new RuntimeException("Tên bài hát tối đa 100 ký tự");
        }

        if (song.getArtist().trim().length() > 50) {
            throw new RuntimeException("Tên ca sĩ tối đa 50 ký tự");
        }

        if (song.getGenre().trim().length() > 30) {
            throw new RuntimeException("Thể loại tối đa 30 ký tự");
        }

        if (song.getLyric() != null && song.getLyric().length() > 5000) {
            throw new RuntimeException("Lời bài hát tối đa 5000 ký tự");
        }
    }
}