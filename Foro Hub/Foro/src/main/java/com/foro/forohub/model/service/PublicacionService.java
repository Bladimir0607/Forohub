package com.foro.forohub.model.service;

import com.foro.forohub.model.domain.Publicacion;
import com.foro.forohub.model.repository.PublicacionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PublicacionService {

    private final PublicacionRepository publicacionRepository;

    public PublicacionService(PublicacionRepository publicacionRepository) {
        this.publicacionRepository = publicacionRepository;
    }

    // Listar todas las publicaciones
    public List<Publicacion> listarPublicaciones() {
        return publicacionRepository.findAll();
    }

    // Guardar una publicación
    public Publicacion guardarPublicacion(Publicacion publicacion) {
        return publicacionRepository.save(publicacion);
    }
}
