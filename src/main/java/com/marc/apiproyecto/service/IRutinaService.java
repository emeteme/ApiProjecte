package com.marc.apiproyecto.service;

import com.marc.apiproyecto.entity.Rutina;
import com.marc.apiproyecto.entity.Usuario;
import java.util.List;

public interface IRutinaService {
    Rutina registrar(Rutina rutina);
    Rutina modificar(Integer id, Rutina rutina);
    List<Rutina> listar();
    Rutina listarPorId(Integer id);
    void eliminarPorId(Integer id);
    List<Rutina> listarPorUsuario(Usuario usuario);
    List<Rutina> buscarPorNombreYUsuario(Usuario usuario, String nombre);
}