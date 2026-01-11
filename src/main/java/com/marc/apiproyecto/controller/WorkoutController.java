package com.marc.apiproyecto.controller;

import com.marc.apiproyecto.entity.Usuario;
import com.marc.apiproyecto.entity.Workout;
import com.marc.apiproyecto.service.impl.UsuarioServiceImpl;
import com.marc.apiproyecto.service.impl.WorkoutServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/workouts")
@Tag(name = "Workouts", description = "API de gestión de entrenamientos")
public class WorkoutController {

    @Autowired
    private WorkoutServiceImpl service;

    @Autowired
    private UsuarioServiceImpl usuarioService;

    // ============================================
    // RUTAS ESPECÍFICAS PRIMERO
    // ============================================

    @Operation(summary = "Listar workouts de un usuario")
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> listarPorUsuario(@PathVariable Integer usuarioId) {
        Usuario usuario = usuarioService.listarPorId(usuarioId);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Usuario no encontrado"));
        }
        return ResponseEntity.ok(service.listarPorUsuario(usuario));
    }

    @Operation(summary = "Listar workouts de un usuario por rango de fechas")
    @GetMapping("/usuario/{usuarioId}/rango")
    public ResponseEntity<?> listarPorUsuarioYRango(
            @PathVariable Integer usuarioId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        Usuario usuario = usuarioService.listarPorId(usuarioId);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Usuario no encontrado"));
        }
        return ResponseEntity.ok(service.listarPorUsuarioYRangoFechas(usuario, inicio, fin));
    }

    @Operation(summary = "Listar workouts de un usuario en una fecha específica")
    @GetMapping("/usuario/{usuarioId}/fecha")
    public ResponseEntity<?> listarPorUsuarioYFecha(
            @PathVariable Integer usuarioId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        Usuario usuario = usuarioService.listarPorId(usuarioId);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Usuario no encontrado"));
        }
        return ResponseEntity.ok(service.listarPorUsuarioYFecha(usuario, fecha));
    }

    // ============================================
    // RUTAS GENÉRICAS DESPUÉS
    // ============================================

    @Operation(summary = "Crear un nuevo workout")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Workout creado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Workout workout) {
        try {
            Workout nuevo = service.registrar(workout);
            return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error al crear el workout"));
        }
    }

    @Operation(summary = "Listar todos los workouts")
    @GetMapping
    public ResponseEntity<List<Workout>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @Operation(summary = "Obtener workout por ID")
    @GetMapping("/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable Integer id) {
        Workout workout = service.listarPorId(id);
        return workout != null ? ResponseEntity.ok(workout)
                : ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Workout no encontrado"));
    }

    @Operation(summary = "Modificar un workout")
    @PutMapping("/{id}")
    public ResponseEntity<?> modificar(@PathVariable Integer id, @Valid @RequestBody Workout workout) {
        try {
            Workout modificado = service.modificar(id, workout);
            return modificado != null ? ResponseEntity.ok(modificado)
                    : ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Workout no encontrado"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @Operation(summary = "Eliminar un workout")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminarPorId(id);
        return ResponseEntity.noContent().build();
    }
}