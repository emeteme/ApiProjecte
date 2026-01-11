package com.marc.apiproyecto.service;

import com.marc.apiproyecto.entity.Usuario;
import java.util.List;

public interface IUsuarioService {
    Usuario registrar(Usuario usuario);
    Usuario modificar(Integer id, Usuario usuario);
    List<Usuario> listar();
    Usuario listarPorId(Integer id);
    void eliminarPorId(Integer id);
    Usuario comprobarUsuario(String correo, String contrasenya);
    Usuario obtenerReferencia(Integer id);
}
