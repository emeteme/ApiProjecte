package com.marc.apiproyecto.service.impl;

import com.marc.apiproyecto.entity.Exercise;
import com.marc.apiproyecto.entity.Workout;
import com.marc.apiproyecto.entity.WorkoutExercise;
import com.marc.apiproyecto.repository.IWorkoutExerciseRepository;
import com.marc.apiproyecto.service.IWorkoutExerciseService;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class WorkoutExerciseServiceImpl implements IWorkoutExerciseService {

    @Autowired
    private IWorkoutExerciseRepository repository;

    @Autowired
    private EntityManager entityManager;

    @Override
    public WorkoutExercise registrar(WorkoutExercise workoutExercise) {
        if (workoutExercise.getWorkout() == null || workoutExercise.getWorkout().getId() == null) {
            throw new IllegalArgumentException("El ID del workout es obligatorio");
        }

        if (workoutExercise.getExercise() == null || workoutExercise.getExercise().getId() == null) {
            throw new IllegalArgumentException("El ID del ejercicio es obligatorio");
        }

        Workout workout = entityManager.getReference(Workout.class, workoutExercise.getWorkout().getId());
        workoutExercise.setWorkout(workout);

        Exercise exercise = entityManager.getReference(Exercise.class, workoutExercise.getExercise().getId());
        workoutExercise.setExercise(exercise);

        return repository.save(workoutExercise);
    }

    @Override
    public WorkoutExercise modificar(Integer id, WorkoutExercise workoutExercise) {
        Optional<WorkoutExercise> op = repository.findById(id);
        if (op.isPresent()) {
            workoutExercise.setId(id);

            if (workoutExercise.getWorkout() != null && workoutExercise.getWorkout().getId() != null) {
                Workout workout = entityManager.getReference(Workout.class, workoutExercise.getWorkout().getId());
                workoutExercise.setWorkout(workout);
            }

            if (workoutExercise.getExercise() != null && workoutExercise.getExercise().getId() != null) {
                Exercise exercise = entityManager.getReference(Exercise.class, workoutExercise.getExercise().getId());
                workoutExercise.setExercise(exercise);
            }

            return repository.save(workoutExercise);
        }
        return null;
    }

    @Override
    @Transactional(readOnly = true)
    public List<WorkoutExercise> listar() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public WorkoutExercise listarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminarPorId(Integer id) {
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WorkoutExercise> listarPorWorkout(Workout workout) {
        return repository.findByWorkout(workout);
    }
}

