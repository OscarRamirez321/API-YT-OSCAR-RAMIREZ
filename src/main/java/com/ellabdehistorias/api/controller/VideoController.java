package com.ellabdehistorias.api.controller;

import com.ellabdehistorias.api.model.Video;
import com.ellabdehistorias.api.repository.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    @Autowired
    private VideoRepository videoRepository;


    @GetMapping
    public List<Video> obtenerTodos() {
        return videoRepository.findAll();
    }


    @PostMapping
    public Video crearVideo(@RequestBody Video video) {
        return videoRepository.save(video);
    }
}