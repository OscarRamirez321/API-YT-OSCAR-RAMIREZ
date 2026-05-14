package com.ellabdehistorias.api.controller;

import com.ellabdehistorias.api.model.Marca;
import com.ellabdehistorias.api.repository.MarcaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marcas")
public class MarcaController {

    @Autowired
    private MarcaRepository marcaRepository;

    // Obtener todas las marcas (Método GET)
    @GetMapping
    public List<Marca> obtenerTodas() {
        return marcaRepository.findAll();
    }

    @PostMapping
    public Marca crearMarca(@RequestBody Marca marca) {
        return marcaRepository.save(marca);
    }
}