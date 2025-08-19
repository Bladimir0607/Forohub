package com.foro.forohub.model.controller;

import com.foro.forohub.model.domain.Publicacion;
import com.foro.forohub.model.service.PublicacionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/publicaciones")
public class PublicacionController {

    private final PublicacionService publicacionService;

    public PublicacionController(PublicacionService publicacionService) {
        this.publicacionService = publicacionService;
    }

    // Obtener todas las publicaciones
    @GetMapping("/todas")
    public List<Publicacion> listarPublicaciones() {
        return publicacionService.listarPublicaciones();
    }

    // Obtener publicación por ID
    @GetMapping("/{id}")
    public Publicacion obtenerPublicacion(@PathVariable Long id) {
        return publicacionService.listarPublicaciones()
                .stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // Crear publicación
    @PostMapping("/crear")
    public Publicacion crearPublicacion(@RequestBody Publicacion publicacion) {
        return publicacionService.guardarPublicacion(publicacion);
    }
}
