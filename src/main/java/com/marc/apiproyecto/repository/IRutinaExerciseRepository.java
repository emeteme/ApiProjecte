package com.marc.apiproyecto.repository;

import com.marc.apiproyecto.entity.Rutina;
import com.marc.apiproyecto.entity.RutinaExercise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IRutinaExerciseRepository extends JpaRepository<RutinaExercise, Integer> {

    //Buscar tots els exercicis d'una rutina
    List<RutinaExercise> findByRutina(Rutina rutina);
}

