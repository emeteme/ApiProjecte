package com.marc.apiproyecto.controller;

import com.marc.apiproyecto.entity.Workout;
import com.marc.apiproyecto.entity.WorkoutExercise;
import com.marc.apiproyecto.service.impl.WorkoutExerciseServiceImpl;
import com.marc.apiproyecto.service.impl.WorkoutServiceImpl;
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
@RequestMapping("/workout-exercises")
@Tag(name = "Workout-Ejercicios", description = "API de ejercicios en workouts")
public class WorkoutExerciseController {

    @Autowired
    private WorkoutExerciseServiceImpl service;

    @Autowired
    private WorkoutServiceImpl workoutService;

    // ============================================
    // RUTAS ESPECÍFICAS PRIMERO
    // ============================================

    @Operation(summary = "Listar ejercicios de un workout")
    @GetMapping("/workout/{workoutId}")
    public ResponseEntity<?> listarPorWorkout(@PathVariable Integer workoutId) {
        Workout workout = workoutService.listarPorId(workoutId);
        if (workout == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Workout no encontrado"));
        }
        return ResponseEntity.ok(service.listarPorWorkout(workout));
    }

    // ============================================
    // RUTAS GENÉRICAS DESPUÉS
    // ============================================

    @Operation(summary = "Añadir ejercicio a un workout")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Ejercicio añadido al workout"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody WorkoutExercise we) {
        try {
            WorkoutExercise nuevo = service.registrar(we);
            return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error al añadir el ejercicio"));
        }
    }

    @Operation(summary = "Listar todos los ejercicios de workouts")
    @GetMapping
    public ResponseEntity<List<WorkoutExercise>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @Operation(summary = "Obtener ejercicio de workout por ID")
    @GetMapping("/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable Integer id) {
        WorkoutExercise we = service.listarPorId(id);
        return we != null ? ResponseEntity.ok(we)
                : ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Registro no encontrado"));
    }

    @Operation(summary = "Modificar ejercicio de un workout")
    @PutMapping("/{id}")
    public ResponseEntity<?> modificar(@PathVariable Integer id, @Valid @RequestBody WorkoutExercise we) {
        try {
            WorkoutExercise modificado = service.modificar(id, we);
            return modificado != null ? ResponseEntity.ok(modificado)
                    : ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Registro no encontrado"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @Operation(summary = "Eliminar ejercicio de un workout")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminarPorId(id);
        return ResponseEntity.noContent().build();
    }
}