package com.example.musicplayer.controller;

import com.example.musicplayer.model.Song;
import com.example.musicplayer.service.SongService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/songs")
public class SongController {

    @Autowired
    private SongService songService;

    private final String MUSIC_FOLDER =
            "uploads/music/";

    private final String IMAGE_FOLDER =
            "uploads/images/";

    @GetMapping
    public String home(Model model) {

        model.addAttribute(
                "songs",
                songService.findAll());

        return "home";
    }

    @GetMapping("/create")
    public String create(Model model) {

        model.addAttribute(
                "song",
                new Song());

        return "create";
    }

    @PostMapping("/save")
    public String save(
            Song song,
            @RequestParam("audio") MultipartFile audio,
            @RequestParam("image") MultipartFile image)
            throws IOException {

        if (audio.isEmpty() || image.isEmpty()) {
            return "redirect:/songs/create";
        }

        Files.createDirectories(Paths.get(MUSIC_FOLDER));
        Files.createDirectories(Paths.get(IMAGE_FOLDER));

        String audioName = audio.getOriginalFilename();
        String imageName = image.getOriginalFilename();

        Files.copy(
                audio.getInputStream(),
                Paths.get(MUSIC_FOLDER, audioName),
                StandardCopyOption.REPLACE_EXISTING);

        Files.copy(
                image.getInputStream(),
                Paths.get(IMAGE_FOLDER, imageName),
                StandardCopyOption.REPLACE_EXISTING);

        song.setFilePath(audioName);
        song.setImagePath(imageName);
        song.setCreatedAt(LocalDateTime.now());

        songService.save(song);

        return "redirect:/songs";
    }

    @GetMapping("/detail/{id}")
    public String detail(
            @PathVariable("id") Long id,
            Model model) {

        model.addAttribute(
                "song",
                songService.findById(id));

        return "detail";
    }

    @GetMapping("/edit/{id}")
    public String edit(
            @PathVariable("id") Long id,
            Model model) {

        model.addAttribute(
                "song",
                songService.findById(id));

        return "edit";
    }

    @PostMapping("/update")
    public String update(
            Song song) {

        songService.update(song);

        return "redirect:/songs";
    }

    @GetMapping("/delete/{id}")
    public String delete(
            @PathVariable("id") Long id) {

        songService.delete(id);

        return "redirect:/songs";
    }
}


