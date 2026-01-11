package com.marc.apiproyecto.service.impl;

import com.marc.apiproyecto.entity.Exercise;
import com.marc.apiproyecto.entity.Rutina;
import com.marc.apiproyecto.entity.RutinaExercise;
import com.marc.apiproyecto.entity.Workout;
import com.marc.apiproyecto.repository.IRutinaExerciseRepository;
import com.marc.apiproyecto.service.IRutinaExerciseService;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class RutinaExerciseServiceImpl implements IRutinaExerciseService {

    @Autowired
    private IRutinaExerciseRepository repository;

    @Autowired
    private EntityManager entityManager;

    @Override
    public RutinaExercise registrar(RutinaExercise rutinaExercise) {

        if (rutinaExercise.getRutina() == null || rutinaExercise.getRutina().getId() == null) {
            throw new IllegalArgumentException("El ID de la rutina es obligatorio");
        }

        if (rutinaExercise.getExercise() == null || rutinaExercise.getExercise().getId() == null) {
            throw new IllegalArgumentException("El ID del ejercicio es obligatorio");
        }

        Rutina rutina = entityManager.getReference(Rutina.class, rutinaExercise.getRutina().getId());
        rutinaExercise.setRutina(rutina);

        Exercise exercise = entityManager.getReference(Exercise.class, rutinaExercise.getExercise().getId());
        rutinaExercise.setExercise(exercise);

        return repository.save(rutinaExercise);
    }

    @Override
    public RutinaExercise modificar(Integer id, RutinaExercise rutinaExercise) {
        Optional<RutinaExercise> op = repository.findById(id);
        if (op.isPresent()) {
            rutinaExercise.setId(id);

            if (rutinaExercise.getRutina() != null && rutinaExercise.getRutina().getId() != null) {
                Rutina rutina = entityManager.getReference(Rutina.class, rutinaExercise.getRutina().getId());
                rutinaExercise.setRutina(rutina);
            }

            if (rutinaExercise.getExercise() != null && rutinaExercise.getExercise().getId() != null) {
                Exercise exercise = entityManager.getReference(Exercise.class, rutinaExercise.getExercise().getId());
                rutinaExercise.setExercise(exercise);
            }

            return repository.save(rutinaExercise);
        }
        return null;
    }

    @Override
    @Transactional(readOnly = true)
    public List<RutinaExercise> listar() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public RutinaExercise listarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminarPorId(Integer id) {
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RutinaExercise> listarPorRutina(Rutina rutina) {
        return repository.findByRutina(rutina);
    }
}

