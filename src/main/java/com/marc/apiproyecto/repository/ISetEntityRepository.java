package com.marc.apiproyecto.repository;

import com.marc.apiproyecto.entity.SetEntity;
import com.marc.apiproyecto.entity.WorkoutExercise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISetEntityRepository extends JpaRepository<SetEntity, Integer> {

    //Buscar tots els sets d'un WorkoutExercise
    List<SetEntity> findByWorkoutExercise(WorkoutExercise workoutExercise);
}

