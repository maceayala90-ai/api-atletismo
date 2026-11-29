package com.atletismo.api_atletismo.controller;

import com.atletismo.api_atletismo.model.Sede;
import com.atletismo.api_atletismo.service.SedeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sedes")
@RequiredArgsConstructor
public class SedeController {

    private final SedeService sedeService;

    @GetMapping
    public ResponseEntity<List<Sede>> listar() {
        return ResponseEntity.ok(sedeService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sede> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(sedeService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Sede> crear(@Valid @RequestBody Sede sede) {
        return ResponseEntity.status(HttpStatus.CREATED).body(sedeService.crear(sede));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sede> actualizar(@PathVariable Long id, @Valid @RequestBody Sede sede) {
        return ResponseEntity.ok(sedeService.actualizar(id, sede));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        sedeService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}