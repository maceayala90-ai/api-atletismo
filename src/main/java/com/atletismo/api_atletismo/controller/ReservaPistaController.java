package com.atletismo.api_atletismo.controller;

import com.atletismo.api_atletismo.model.ReservaPista;
import com.atletismo.api_atletismo.service.ReservaPistaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservas")
@RequiredArgsConstructor
public class ReservaPistaController {

    private final ReservaPistaService reservaPistaService;

    @GetMapping
    public ResponseEntity<List<ReservaPista>> listar() {
        return ResponseEntity.ok(reservaPistaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservaPista> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(reservaPistaService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<ReservaPista> crear(@Valid @RequestBody ReservaPista reserva) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservaPistaService.crear(reserva));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservaPista> actualizar(@PathVariable Long id, @Valid @RequestBody ReservaPista reserva) {
        return ResponseEntity.ok(reservaPistaService.actualizar(id, reserva));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        reservaPistaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}