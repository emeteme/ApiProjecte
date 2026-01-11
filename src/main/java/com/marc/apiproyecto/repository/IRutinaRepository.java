package com.marc.apiproyecto.repository;

import com.marc.apiproyecto.entity.Rutina;
import com.marc.apiproyecto.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IRutinaRepository extends JpaRepository<Rutina, Integer> {

    //Buscar totes les rutines d'un usuari
    List<Rutina> findByUsuario(Usuario usuario);

    //Buscar per nom de rutina i usuari
    List<Rutina> findByUsuarioAndNombreContainingIgnoreCase(Usuario usuario, String nombre);
}
