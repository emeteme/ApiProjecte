package com.marc.apiproyecto.controller;

import com.marc.apiproyecto.entity.Exercise;
import com.marc.apiproyecto.service.impl.ExerciseServiceImpl;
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
@RequestMapping("/exercises")
public class ExerciseController {

    @Autowired
    private ExerciseServiceImpl service;

    // ============================================
    // RUTAS ESPECÍFICAS PRIMERO
    // ============================================

    @Operation(summary = "Buscar ejercicios por nombre")
    @GetMapping("/buscar")
    public ResponseEntity<List<Exercise>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(service.buscarPorNombre(nombre));
    }

    @Operation(summary = "Buscar ejercicios por músculo")
    @GetMapping("/musculo/{musculo}")
    public ResponseEntity<List<Exercise>> buscarPorMusculo(@PathVariable String musculo) {
        return ResponseEntity.ok(service.buscarPorMusculo(musculo));
    }

    @Operation(summary = "Buscar ejercicios por equipamiento")
    @GetMapping("/equipamiento/{equipamiento}")
    public ResponseEntity<List<Exercise>> buscarPorEquipamiento(@PathVariable String equipamiento) {
        return ResponseEntity.ok(service.buscarPorEquipamiento(equipamiento));
    }

    // ============================================
    // RUTAS GENÉRICAS DESPUÉS
    // ============================================

    @Operation(summary = "Registrar un nuevo ejercicio")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Ejercicio creado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Exercise exercise) {
        try {
            Exercise nuevo = service.registrar(exercise);
            return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @Operation(summary = "Listar todos los ejercicios")
    @GetMapping
    public ResponseEntity<List<Exercise>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @Operation(summary = "Obtener ejercicio por ID")
    @GetMapping("/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable Integer id) {
        Exercise exercise = service.listarPorId(id);
        return exercise != null ? ResponseEntity.ok(exercise)
                : ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Ejercicio no encontrado"));
    }

    @Operation(summary = "Modificar un ejercicio")
    @PutMapping("/{id}")
    public ResponseEntity<?> modificar(@PathVariable Integer id, @Valid @RequestBody Exercise exercise) {
        Exercise modificado = service.modificar(id, exercise);
        return modificado != null ? ResponseEntity.ok(modificado)
                : ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Ejercicio no encontrado"));
    }

    @Operation(summary = "Eliminar un ejercicio")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminarPorId(id);
        return ResponseEntity.noContent().build();
    }
}