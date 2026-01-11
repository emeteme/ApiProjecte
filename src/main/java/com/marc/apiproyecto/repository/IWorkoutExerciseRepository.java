package com.marc.apiproyecto.repository;

import com.marc.apiproyecto.entity.Workout;
import com.marc.apiproyecto.entity.WorkoutExercise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IWorkoutExerciseRepository extends JpaRepository<WorkoutExercise, Integer> {

    //Buscar tots els exercicis d'un workout
    List<WorkoutExercise> findByWorkout(Workout workout);
}
