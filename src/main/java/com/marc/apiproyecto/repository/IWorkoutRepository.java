package com.marc.apiproyecto.repository;

import com.marc.apiproyecto.entity.Usuario;
import com.marc.apiproyecto.entity.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IWorkoutRepository extends JpaRepository<Workout, Integer> {
    List<Workout> findByUsuario(Usuario usuario);
    List<Workout> findByUsuarioAndFechaBetween(Usuario usuario, LocalDate inicio, LocalDate fin);
    List<Workout> findByUsuarioAndFecha(Usuario usuario, LocalDate fecha);
}