package com.marc.apiproyecto.controller;

import com.marc.apiproyecto.entity.Usuario;
import com.marc.apiproyecto.service.impl.EmailService;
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
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioServiceImpl service;

    @Autowired
    private EmailService emailService;

    @Operation(summary = "Login - Comprobar credenciales")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Credenciales correctas"),
            @ApiResponse(responseCode = "401", description = "Credenciales incorrectas")
    })
    @GetMapping("/login")
    public ResponseEntity<?> login(
            @RequestParam String correo,
            @RequestParam String contrasenya) {
        Usuario usuario = service.comprobarUsuario(correo, contrasenya);
        return usuario != null ? ResponseEntity.ok(usuario)
                : ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "Credenciales incorrectas"));
    }

    @Operation(summary = "Registrar un nuevo usuario")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuario creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Usuario usuario) {
        try {
            Usuario nuevoUsuario = service.registrar(usuario);

            // Enviar email de bienvenida
            try {
                emailService.enviarEmailBienvenida(
                        nuevoUsuario.getCorreo(),
                        nuevoUsuario.getNombre(),
                        usuario.getContrasenya()  // Contraseña original antes de encriptar
                );
            } catch (Exception e) {
                // Log error pero no fallar el registro
                System.err.println("Error enviando email: " + e.getMessage());
            }

            return new ResponseEntity<>(nuevoUsuario, HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Error al crear el usuario: " + e.getMessage()));
        }
    }

    @Operation(summary = "Listar todos los usuarios")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de usuarios")
    })
    @GetMapping
    public ResponseEntity<List<Usuario>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @Operation(summary = "Obtener un usuario por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario encontrado"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable Integer id) {
        Usuario usuario = service.listarPorId(id);
        return usuario != null ? ResponseEntity.ok(usuario)
                : ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Usuario no encontrado"));
    }

    @Operation(summary = "Modificar un usuario existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario modificado"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<?> modificar(@PathVariable Integer id, @Valid @RequestBody Usuario usuario) {
        Usuario modificado = service.modificar(id, usuario);
        return modificado != null ? ResponseEntity.ok(modificado)
                : ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Usuario no encontrado"));
    }

    @Operation(summary = "Eliminar un usuario")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Usuario eliminado"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPorId(@PathVariable Integer id) {
        service.eliminarPorId(id);
        return ResponseEntity.noContent().build();
    }


}