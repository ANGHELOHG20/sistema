package com.utp.edu.sistema.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.utp.edu.sistema.model.Usuario;

public interface UsuarioRepository extends JpaRepository <Usuario, Integer>{
    
}
