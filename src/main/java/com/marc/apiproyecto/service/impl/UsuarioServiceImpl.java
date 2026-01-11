package com.marc.apiproyecto.service.impl;

import com.marc.apiproyecto.entity.Usuario;
import com.marc.apiproyecto.repository.IUsuarioRepository;
import com.marc.apiproyecto.service.IUsuarioService;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UsuarioServiceImpl implements IUsuarioService {

    @Autowired
    private IUsuarioRepository repository;

    @Autowired
    private EntityManager entityManager;

    @Override
    public Usuario registrar(Usuario usuario) {
        return repository.save(usuario);
    }

    @Override
    public Usuario modificar(Integer id, Usuario usuario) {
        Optional<Usuario> op = repository.findById(id);
        if (op.isPresent()) {
            usuario.setId(id);
            return repository.save(usuario);
        }
        return null;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Usuario> listar() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario listarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminarPorId(Integer id) {
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario comprobarUsuario(String correo, String contrasenya) {
        return repository.comprobarUsuario(correo, contrasenya).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario obtenerReferencia(Integer id) {
        return entityManager.getReference(Usuario.class, id);
    }
}