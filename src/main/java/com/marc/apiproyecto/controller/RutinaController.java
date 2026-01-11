package com.marc.apiproyecto.controller;

import com.marc.apiproyecto.entity.Rutina;
import com.marc.apiproyecto.entity.Usuario;
import com.marc.apiproyecto.service.impl.RutinaServiceImpl;
import com.marc.apiproyecto.service.impl.UsuarioServiceImpl;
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
@RequestMapping("/rutinas")
public class RutinaController {

    @Autowired
    private RutinaServiceImpl service;

    @Autowired
    private UsuarioServiceImpl usuarioService;

    // ============================================
    // RUTAS ESPECÍFICAS PRIMERO
    // ============================================

    @Operation(summary = "Listar rutinas de un usuario")
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> listarPorUsuario(@PathVariable Integer usuarioId) {
        Usuario usuario = usuarioService.listarPorId(usuarioId);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Usuario no encontrado"));
        }
        return ResponseEntity.ok(service.listarPorUsuario(usuario));
    }

    @Operation(summary = "Buscar rutinas por nombre y usuario")
    @GetMapping("/usuario/{usuarioId}/buscar")
    public ResponseEntity<?> buscarPorNombreYUsuario(
            @PathVariable Integer usuarioId,
            @RequestParam String nombre) {
        Usuario usuario = usuarioService.listarPorId(usuarioId);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Usuario no encontrado"));
        }
        return ResponseEntity.ok(service.buscarPorNombreYUsuario(usuario, nombre));
    }

    // ============================================
    // RUTAS GENÉRICAS DESPUÉS
    // ============================================

    @Operation(summary = "Crear una nueva rutina")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Rutina creada"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Rutina rutina) {
        try {
            Rutina nueva = service.registrar(rutina);
            return new ResponseEntity<>(nueva, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error al crear la rutina"));
        }
    }

    @Operation(summary = "Listar todas las rutinas")
    @GetMapping
    public ResponseEntity<List<Rutina>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @Operation(summary = "Obtener rutina por ID")
    @GetMapping("/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable Integer id) {
        Rutina rutina = service.listarPorId(id);
        return rutina != null ? ResponseEntity.ok(rutina)
                : ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Rutina no encontrada"));
    }

    @Operation(summary = "Modificar una rutina")
    @PutMapping("/{id}")
    public ResponseEntity<?> modificar(@PathVariable Integer id, @Valid @RequestBody Rutina rutina) {
        try {
            Rutina modificada = service.modificar(id, rutina);
            return modificada != null ? ResponseEntity.ok(modificada)
                    : ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Rutina no encontrada"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @Operation(summary = "Eliminar una rutina")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminarPorId(id);
        return ResponseEntity.noContent().build();
    }
}