package com.atletismo.api_atletismo.controller;

import com.atletismo.api_atletismo.model.Disciplina;
import com.atletismo.api_atletismo.service.DisciplinaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/disciplinas")
@RequiredArgsConstructor
public class DisciplinaController {

    private final DisciplinaService disciplinaService;

    @GetMapping
    public ResponseEntity<List<Disciplina>> listar() {
        return ResponseEntity.ok(disciplinaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Disciplina> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(disciplinaService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Disciplina> crear(@Valid @RequestBody Disciplina disciplina) {
        return ResponseEntity.status(HttpStatus.CREATED).body(disciplinaService.crear(disciplina));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Disciplina> actualizar(@PathVariable Long id, @Valid @RequestBody Disciplina disciplina) {
        return ResponseEntity.ok(disciplinaService.actualizar(id, disciplina));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        disciplinaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}