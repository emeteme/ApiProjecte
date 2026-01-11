package com.marc.apiproyecto.service.impl;

import com.marc.apiproyecto.entity.Exercise;
import com.marc.apiproyecto.repository.IExerciseRepository;
import com.marc.apiproyecto.service.IExerciseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ExerciseServiceImpl implements IExerciseService {

    @Autowired
    private IExerciseRepository repository;

    @Override
    public Exercise registrar(Exercise exercise) {
        return repository.save(exercise);
    }

    @Override
    public Exercise modificar(Integer id, Exercise exercise) {
        Optional<Exercise> op = repository.findById(id);
        if (op.isPresent()) {
            exercise.setId(id);
            return repository.save(exercise);
        }
        return null;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Exercise> listar() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Exercise listarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminarPorId(Integer id) {
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Exercise> buscarPorMusculo(String musculo) {
        return repository.findByMusculoIgnoreCase(musculo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Exercise> buscarPorEquipamiento(String equipamiento) {
        return repository.findByEquipamientoIgnoreCase(equipamiento);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Exercise> buscarPorNombre(String nombre) {
        return repository.findByNombreContainingIgnoreCase(nombre);
    }
}