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

    @GetMapping("/{id}")
    public Marca obtenerPorId(@PathVariable Long id) {
        return marcaRepository.findById(id).orElse(null);
    }

    // Actualizar una marca existente (PUT)
    @PutMapping("/{id}")
    public Marca actualizarMarca(@PathVariable Long id, @RequestBody Marca marcaDetalles) {
        Marca marca = marcaRepository.findById(id).orElse(null);
        if (marca != null) {
            marca.setNombre(marcaDetalles.getNombre());
            marca.setSector(marcaDetalles.getSector());
            return marcaRepository.save(marca);
        }
        return null;
    }

    // Eliminar una marca (DELETE)
    @DeleteMapping("/{id}")
    public void eliminarMarca(@PathVariable Long id) {
        marcaRepository.deleteById(id);
    }
}