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
    @GetMapping("/{id}")
    public Video obtenerPorId(@PathVariable Long id) {
        return videoRepository.findById(id).orElse(null);
    }

    // Actualizar un video existente (PUT)
    @PutMapping("/{id}")
    public Video actualizarVideo(@PathVariable Long id, @RequestBody Video videoDetalles) {
        Video video = videoRepository.findById(id).orElse(null);
        if (video != null) {
            video.setTitulo(videoDetalles.getTitulo());
            video.setEstado(videoDetalles.getEstado());
            // No actualizamos la marca aquí por simplicidad, solo los detalles del video
            return videoRepository.save(video);
        }
        return null;
    }

    // Eliminar un video (DELETE)
    @DeleteMapping("/{id}")
    public void eliminarVideo(@PathVariable Long id) {
        videoRepository.deleteById(id);
    }
}