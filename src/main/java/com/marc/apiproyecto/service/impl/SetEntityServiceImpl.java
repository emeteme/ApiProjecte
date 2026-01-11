package com.marc.apiproyecto.service.impl;

import com.marc.apiproyecto.entity.SetEntity;
import com.marc.apiproyecto.entity.WorkoutExercise;
import com.marc.apiproyecto.repository.ISetEntityRepository;
import com.marc.apiproyecto.service.ISetEntityService;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class SetEntityServiceImpl implements ISetEntityService {
    @Autowired
    private ISetEntityRepository repository;

    @Autowired
    private EntityManager entityManager;

    @Override
    public SetEntity registrar(SetEntity setEntity) {
        if (setEntity.getWorkoutExercise() == null || setEntity.getWorkoutExercise().getId() == null) {
            throw new IllegalArgumentException("El ID del workout exercise es obligatorio");
        }

        WorkoutExercise we = entityManager.getReference(WorkoutExercise.class, setEntity.getWorkoutExercise().getId());
        setEntity.setWorkoutExercise(we);

        return repository.save(setEntity);
    }

    @Override
    public SetEntity modificar(Integer id, SetEntity setEntity) {
        Optional<SetEntity> op = repository.findById(id);
        if (op.isPresent()) {
            setEntity.setId(id);

            if (setEntity.getWorkoutExercise() != null && setEntity.getWorkoutExercise().getId() != null) {
                WorkoutExercise we = entityManager.getReference(WorkoutExercise.class, setEntity.getWorkoutExercise().getId());
                setEntity.setWorkoutExercise(we);
            }

            return repository.save(setEntity);
        }
        return null;
    }

    @Override
    @Transactional(readOnly = true)
    public List<SetEntity> listar() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public SetEntity listarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminarPorId(Integer id) {
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SetEntity> listarPorWorkoutExercise(WorkoutExercise workoutExercise) {
        return repository.findByWorkoutExercise(workoutExercise);
    }
}
