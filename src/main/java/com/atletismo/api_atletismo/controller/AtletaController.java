package com.atletismo.api_atletismo.controller;

import com.atletismo.api_atletismo.model.Atleta;
import com.atletismo.api_atletismo.service.AtletaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/atletas")
@RequiredArgsConstructor
public class AtletaController {

    private final AtletaService atletaService;

    @GetMapping
    public ResponseEntity<List<Atleta>> listar() {
        return ResponseEntity.ok(atletaService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Atleta> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(atletaService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Atleta> crear(@Valid @RequestBody Atleta atleta) {
        return ResponseEntity.status(HttpStatus.CREATED).body(atletaService.crear(atleta));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Atleta> actualizar(@PathVariable Long id, @Valid @RequestBody Atleta atleta) {
        return ResponseEntity.ok(atletaService.actualizar(id, atleta));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        atletaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}