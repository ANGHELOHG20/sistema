package com.utp.edu.sistema.model;

import java.time.LocalDate;

import com.utp.edu.sistema.enums.EstadoReclamo;
import com.utp.edu.sistema.model.Cliente;
import com.utp.edu.sistema.model.Poliza;
import com.utp.edu.sistema.model.Usuario;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Reclamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reclamo")
    private int idReclamo;
    private String descripcion;
    private LocalDate fecha;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_reclamo")
    private EstadoReclamo estadoReclamo;

    @ManyToOne
    @JoinColumn(name = "id_poliza")
    private Poliza poliza;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

}
