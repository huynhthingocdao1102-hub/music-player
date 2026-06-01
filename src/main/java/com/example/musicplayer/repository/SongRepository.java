package com.example.musicplayer.repository;

import com.example.musicplayer.model.Song;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class SongRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Song> findAll() {
        return entityManager.createQuery(
                "FROM Song ORDER BY createdAt DESC",
                Song.class
        ).getResultList();
    }

    public Song findById(Long id) {
        return entityManager.find(Song.class, id);
    }

    public void save(Song song) {

        if (song.getId() == null) {
            entityManager.persist(song);
        } else {
            entityManager.merge(song);
        }
    }

    public void delete(Long id) {

        Song song = findById(id);

        if (song != null) {
            entityManager.remove(song);
        }
    }
}