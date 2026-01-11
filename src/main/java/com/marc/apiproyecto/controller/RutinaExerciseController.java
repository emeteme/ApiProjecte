package com.marc.apiproyecto.controller;

import com.marc.apiproyecto.entity.Rutina;
import com.marc.apiproyecto.entity.RutinaExercise;
import com.marc.apiproyecto.service.impl.RutinaExerciseServiceImpl;
import com.marc.apiproyecto.service.impl.RutinaServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/rutina-exercises")
public class RutinaExerciseController {

    @Autowired
    private RutinaExerciseServiceImpl service;

    @Autowired
    private RutinaServiceImpl rutinaService;

    // ============================================
    // RUTAS ESPECÍFICAS PRIMERO
    // ============================================

    @Operation(summary = "Listar ejercicios de una rutina")
    @GetMapping("/rutina/{rutinaId}")
    public ResponseEntity<?> listarPorRutina(@PathVariable Integer rutinaId) {
        Rutina rutina = rutinaService.listarPorId(rutinaId);
        if (rutina == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Rutina no encontrada"));
        }
        return ResponseEntity.ok(service.listarPorRutina(rutina));
    }

    // ============================================
    // RUTAS GENÉRICAS DESPUÉS
    // ============================================

    @Operation(summary = "Añadir ejercicio a una rutina")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Ejercicio añadido a la rutina"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody RutinaExercise re) {
        try {
            RutinaExercise nuevo = service.registrar(re);
            return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error al añadir el ejercicio"));
        }
    }

    @Operation(summary = "Listar todos los ejercicios de rutinas")
    @GetMapping
    public ResponseEntity<List<RutinaExercise>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @Operation(summary = "Obtener ejercicio de rutina por ID")
    @GetMapping("/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable Integer id) {
        RutinaExercise re = service.listarPorId(id);
        return re != null ? ResponseEntity.ok(re)
                : ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Registro no encontrado"));
    }

    @Operation(summary = "Modificar ejercicio de una rutina")
    @PutMapping("/{id}")
    public ResponseEntity<?> modificar(@PathVariable Integer id, @Valid @RequestBody RutinaExercise re) {
        try {
            RutinaExercise modificado = service.modificar(id, re);
            return modificado != null ? ResponseEntity.ok(modificado)
                    : ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Registro no encontrado"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @Operation(summary = "Eliminar ejercicio de una rutina")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminarPorId(id);
        return ResponseEntity.noContent().build();
    }
}