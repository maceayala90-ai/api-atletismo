package com.atletismo.api_atletismo.controller;

import com.atletismo.api_atletismo.model.Pista;
import com.atletismo.api_atletismo.service.PistaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pistas")
@RequiredArgsConstructor
public class PistaController {

    private final PistaService pistaService;

    @GetMapping
    public ResponseEntity<List<Pista>> listar() {
        return ResponseEntity.ok(pistaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pista> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pistaService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Pista> crear(@Valid @RequestBody Pista pista) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pistaService.crear(pista));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pista> actualizar(@PathVariable Long id, @Valid @RequestBody Pista pista) {
        return ResponseEntity.ok(pistaService.actualizar(id, pista));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pistaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}