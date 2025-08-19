package com.foro.forohub.model.controller;

import com.foro.forohub.model.domain.Topico;
import com.foro.forohub.model.service.TopicoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/topicos")
public class TopicoController {

    private final TopicoService topicoService;

    public TopicoController(TopicoService topicoService) {
        this.topicoService = topicoService;
    }

    @GetMapping("/listartopicos")
    public List<Topico> listarTopicos() {
        return topicoService.listarTopicos();
    }

    @PostMapping("/creartopicos")
    public Topico crearTopico(@RequestBody Topico topico) {
        return topicoService.crearTopico(topico);
    }

    @GetMapping("/obtenerTopico/{id}")
    public ResponseEntity<Topico> obtenerTopico(@PathVariable Long id) {
        return topicoService.obtenerTopico(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/actualizarTopico/{id}")
    public ResponseEntity<Topico> actualizarTopico(@PathVariable Long id, @RequestBody Topico topico) {
        Topico actualizado = topicoService.actualizarTopico(id, topico);
        if (actualizado == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/eliminarTopico/{id}")
    public ResponseEntity<Void> eliminarTopico(@PathVariable Long id) {
        topicoService.eliminarTopico(id);
        return ResponseEntity.noContent().build();
    }
}
