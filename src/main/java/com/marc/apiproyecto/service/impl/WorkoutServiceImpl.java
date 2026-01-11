package com.marc.apiproyecto.service.impl;

import com.marc.apiproyecto.entity.Usuario;
import com.marc.apiproyecto.entity.Workout;
import com.marc.apiproyecto.repository.IWorkoutRepository;
import com.marc.apiproyecto.service.IWorkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class WorkoutServiceImpl implements IWorkoutService {

    @Autowired
    private IWorkoutRepository repository;

    @Autowired
    private UsuarioServiceImpl usuarioService;

    @Override
    public Workout registrar(Workout workout) {
        if (workout.getUsuario() == null || workout.getUsuario().getId() == null) {
            throw new IllegalArgumentException("El ID del usuario es obligatorio");
        }

        Usuario usuario = usuarioService.obtenerReferencia(workout.getUsuario().getId());
        workout.setUsuario(usuario);
        return repository.save(workout);
    }

    @Override
    public Workout modificar(Integer id, Workout workout) {
        Optional<Workout> op = repository.findById(id);
        if (op.isPresent()) {
            workout.setId(id);

            if (workout.getUsuario() != null && workout.getUsuario().getId() != null) {
                Usuario usuario = usuarioService.obtenerReferencia(workout.getUsuario().getId());
                workout.setUsuario(usuario);
            }

            return repository.save(workout);
        }
        return null;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Workout> listar() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Workout listarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminarPorId(Integer id) {
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Workout> listarPorUsuario(Usuario usuario) {
        return repository.findByUsuario(usuario);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Workout> listarPorUsuarioYRangoFechas(Usuario usuario, LocalDate inicio, LocalDate fin) {
        return repository.findByUsuarioAndFechaBetween(usuario, inicio, fin);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Workout> listarPorUsuarioYFecha(Usuario usuario, LocalDate fecha) {
        return repository.findByUsuarioAndFecha(usuario, fecha);
    }
}

