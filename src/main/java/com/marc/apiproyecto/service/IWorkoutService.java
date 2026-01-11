package com.marc.apiproyecto.service;

import com.marc.apiproyecto.entity.Workout;
import com.marc.apiproyecto.entity.Usuario;
import java.time.LocalDate;
import java.util.List;

public interface IWorkoutService {
    Workout registrar(Workout workout);
    Workout modificar(Integer id, Workout workout);
    List<Workout> listar();
    Workout listarPorId(Integer id);
    void eliminarPorId(Integer id);
    List<Workout> listarPorUsuario(Usuario usuario);
    List<Workout> listarPorUsuarioYRangoFechas(Usuario usuario, LocalDate inicio, LocalDate fin);
    List<Workout> listarPorUsuarioYFecha(Usuario usuario, LocalDate fecha);
}
