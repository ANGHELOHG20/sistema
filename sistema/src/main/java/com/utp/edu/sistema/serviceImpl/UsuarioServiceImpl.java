package com.utp.edu.sistema.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.utp.edu.sistema.model.Usuario;
import com.utp.edu.sistema.repository.UsuarioRepository;
import com.utp.edu.sistema.service.UsuarioService;

@Service
public class UsuarioServiceImpl implements UsuarioService{

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @Override
    public void crearUsuario(Usuario usuario) {
        usuarioRepository.save(usuario);
    }

    @Override
    public Usuario ObtenerUsuarioPorId(Integer idUsuario) {
        return usuarioRepository.findById(idUsuario)
        .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    @Override
    public void actualizarUsuario(Usuario usuario) {
        Usuario usuarioExiste = usuarioRepository.findById(usuario.getIdUsuario())
        .orElseThrow(()-> new RuntimeException("Usuario no encontrado"));

        usuarioExiste.setAlias(usuario.getAlias());
        usuarioExiste.setRol(usuario.getRol());

        usuarioRepository.save(usuarioExiste);
    }

    @Override
    public void eliminarUsuario(Integer idUsuario) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
        .orElseThrow(()-> new RuntimeException("Usuario no encontrado"));

        usuarioRepository.delete(usuario);
    }
}

