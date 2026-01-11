package com.marc.apiproyecto.service.impl;

import com.marc.apiproyecto.entity.Rutina;
import com.marc.apiproyecto.entity.Usuario;
import com.marc.apiproyecto.repository.IRutinaRepository;
import com.marc.apiproyecto.service.IRutinaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class RutinaServiceImpl implements IRutinaService {

    @Autowired
    private IRutinaRepository repository;

    @Autowired
    private UsuarioServiceImpl usuarioService;

    @Override
    public Rutina registrar(Rutina rutina) {

        if (rutina.getUsuario() == null || rutina.getUsuario().getId() == null) {
            throw new IllegalArgumentException("El ID del usuario es obligatorio");
        }

        Usuario usuario = usuarioService.obtenerReferencia(rutina.getUsuario().getId());
        rutina.setUsuario(usuario);
        return repository.save(rutina);
    }

    @Override
    public Rutina modificar(Integer id, Rutina rutina) {
        Optional<Rutina> op = repository.findById(id);
        if (op.isPresent()) {
            rutina.setId(id);

            if (rutina.getUsuario() != null && rutina.getUsuario().getId() != null) {
                Usuario usuario = usuarioService.obtenerReferencia(rutina.getUsuario().getId());
                rutina.setUsuario(usuario);
            }

            return repository.save(rutina);
        }
        return null;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rutina> listar() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Rutina listarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminarPorId(Integer id) {
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rutina> listarPorUsuario(Usuario usuario) {
        return repository.findByUsuario(usuario);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rutina> buscarPorNombreYUsuario(Usuario usuario, String nombre) {
        return repository.findByUsuarioAndNombreContainingIgnoreCase(usuario, nombre);
    }
}

