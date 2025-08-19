package com.foro.forohub.model.service;

import com.foro.forohub.model.domain.Topico;
import com.foro.forohub.model.repository.TopicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TopicoService {

    private final TopicoRepository topicoRepository;

    public TopicoService(TopicoRepository topicoRepository) {
        this.topicoRepository = topicoRepository;
    }

    public List<Topico> listarTopicos() {
        return topicoRepository.findAll();
    }

    public Topico crearTopico(Topico topico) {
        return topicoRepository.save(topico);
    }

    public Optional<Topico> obtenerTopico(Long id) {
        return topicoRepository.findById(id);
    }

    public Topico actualizarTopico(Long id, Topico topicoActualizado) {
        return topicoRepository.findById(id)
                .map(topico -> {
                    topico.setTitulo(topicoActualizado.getTitulo());
                    topico.setContenido(topicoActualizado.getContenido());
                    return topicoRepository.save(topico);
                })
                .orElse(null);
    }

    public void eliminarTopico(Long id) {
        topicoRepository.deleteById(id);
    }
}
