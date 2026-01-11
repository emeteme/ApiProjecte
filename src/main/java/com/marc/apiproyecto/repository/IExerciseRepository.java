package com.marc.apiproyecto.repository;

import com.marc.apiproyecto.entity.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IExerciseRepository extends JpaRepository<Exercise, Integer> {

    //Buscar exercises per musculo
    List<Exercise> findByMusculoIgnoreCase(String musculo);

    //Buscar exercises per equipamiento
    List<Exercise> findByEquipamientoIgnoreCase(String equipamiento);

    //Buscar per nom parcial
    List<Exercise> findByNombreContainingIgnoreCase(String nombre);
}
