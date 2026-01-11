package com.marc.apiproyecto.repository;

import com.marc.apiproyecto.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IUsuarioRepository extends JpaRepository<Usuario, Integer> {
    @Query("SELECT u FROM Usuario u WHERE u.correo = :correo AND u.contrasenya = :contrasenya")
    Optional<Usuario> comprobarUsuario(@Param("correo") String correo, @Param("contrasenya") String contrasenya);

    Optional<Usuario> findByCorreo(String correo);
}