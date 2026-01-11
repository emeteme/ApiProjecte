package com.marc.apiproyecto.service;

import com.marc.apiproyecto.entity.Rutina;
import com.marc.apiproyecto.entity.RutinaExercise;
import java.util.List;

public interface IRutinaExerciseService {
    RutinaExercise registrar(RutinaExercise rutinaExercise);
    RutinaExercise modificar(Integer id, RutinaExercise rutinaExercise);
    List<RutinaExercise> listar();
    RutinaExercise listarPorId(Integer id);
    void eliminarPorId(Integer id);
    List<RutinaExercise> listarPorRutina(Rutina rutina);
}

