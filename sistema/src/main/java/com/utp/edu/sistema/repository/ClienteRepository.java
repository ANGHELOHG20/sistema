package com.utp.edu.sistema.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.utp.edu.sistema.model.Cliente;

public interface ClienteRepository extends JpaRepository <Cliente, Integer>{
    
}
