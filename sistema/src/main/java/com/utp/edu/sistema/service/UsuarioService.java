package com.utp.edu.sistema.service;

import java.util.List;

import com.utp.edu.sistema.model.Usuario;

public interface UsuarioService {

    public List<Usuario> listarUsuarios();
    public void crearUsuario(Usuario usuario);
    public Usuario ObtenerUsuarioPorId(Integer idUsuario);
    public void actualizarUsuario(Usuario usuario);
    public void eliminarUsuario(Integer idUsuario);
    
}
