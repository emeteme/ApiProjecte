package com.marc.apiproyecto.controller;

import com.marc.apiproyecto.entity.SetEntity;
import com.marc.apiproyecto.entity.WorkoutExercise;
import com.marc.apiproyecto.service.impl.SetEntityServiceImpl;
import com.marc.apiproyecto.service.impl.WorkoutExerciseServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/sets")
@Tag(name = "Sets", description = "API de gestión de series de ejercicios")
public class SetEntityController {

    @Autowired
    private SetEntityServiceImpl service;

    @Autowired
    private WorkoutExerciseServiceImpl workoutExerciseService;

    // ============================================
    // RUTAS ESPECÍFICAS PRIMERO
    // ============================================

    @Operation(summary = "Listar series de un ejercicio de workout")
    @GetMapping("/workout-exercise/{workoutExerciseId}")
    public ResponseEntity<?> listarPorWorkoutExercise(@PathVariable Integer workoutExerciseId) {
        WorkoutExercise we = workoutExerciseService.listarPorId(workoutExerciseId);
        if (we == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Workout Exercise no encontrado"));
        }
        return ResponseEntity.ok(service.listarPorWorkoutExercise(we));
    }

    // ============================================
    // RUTAS GENÉRICAS DESPUÉS
    // ============================================

    @Operation(summary = "Registrar una nueva serie")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Serie creada"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody SetEntity set) {
        try {
            SetEntity nuevo = service.registrar(set);
            return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error al crear la serie"));
        }
    }

    @Operation(summary = "Listar todas las series")
    @GetMapping
    public ResponseEntity<List<SetEntity>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @Operation(summary = "Obtener serie por ID")
    @GetMapping("/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable Integer id) {
        SetEntity set = service.listarPorId(id);
        return set != null ? ResponseEntity.ok(set)
                : ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Serie no encontrada"));
    }

    @Operation(summary = "Modificar una serie")
    @PutMapping("/{id}")
    public ResponseEntity<?> modificar(@PathVariable Integer id, @Valid @RequestBody SetEntity set) {
        try {
            SetEntity modificado = service.modificar(id, set);
            return modificado != null ? ResponseEntity.ok(modificado)
                    : ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Serie no encontrada"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @Operation(summary = "Eliminar una serie")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminarPorId(id);
        return ResponseEntity.noContent().build();
    }
}