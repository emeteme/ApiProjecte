package com.marc.apiproyecto.service;

import com.marc.apiproyecto.entity.Workout;
import com.marc.apiproyecto.entity.WorkoutExercise;
import java.util.List;

public interface IWorkoutExerciseService {
    WorkoutExercise registrar(WorkoutExercise workoutExercise);

    WorkoutExercise modificar(Integer id, WorkoutExercise workoutExercise);

    List<WorkoutExercise> listar();

    WorkoutExercise listarPorId(Integer id);

    void eliminarPorId(Integer id);

    List<WorkoutExercise> listarPorWorkout(Workout workout);
}