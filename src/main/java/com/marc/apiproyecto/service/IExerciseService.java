package com.marc.apiproyecto.service;

import com.marc.apiproyecto.entity.Exercise;
import java.util.List;

public interface IExerciseService {
    Exercise registrar(Exercise exercise);
    Exercise modificar(Integer id, Exercise exercise);
    List<Exercise> listar();
    Exercise listarPorId(Integer id);
    void eliminarPorId(Integer id);
    List<Exercise> buscarPorMusculo(String musculo);
    List<Exercise> buscarPorEquipamiento(String equipamiento);
    List<Exercise> buscarPorNombre(String nombre);
}

