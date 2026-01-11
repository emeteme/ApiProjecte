package com.marc.apiproyecto.service;

import com.marc.apiproyecto.entity.SetEntity;
import com.marc.apiproyecto.entity.WorkoutExercise;
import java.util.List;

public interface ISetEntityService {
    SetEntity registrar(SetEntity setEntity);
    SetEntity modificar(Integer id, SetEntity setEntity);
    List<SetEntity> listar();
    SetEntity listarPorId(Integer id);
    void eliminarPorId(Integer id);
    List<SetEntity> listarPorWorkoutExercise(WorkoutExercise workoutExercise);
}