CREATE DATABASE music_player;

USE music_player;

CREATE TABLE songs
(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    artist VARCHAR(255) NOT NULL,
    genre VARCHAR(255),
    lyric TEXT,
    file_path VARCHAR(500),
    image_path VARCHAR(500),
    created_at DATETIME
);