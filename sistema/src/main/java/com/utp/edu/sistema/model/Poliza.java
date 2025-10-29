package com.utp.edu.sistema.model;

import java.time.LocalDate;

import com.utp.edu.sistema.enums.EstadoPoliza;
import com.utp.edu.sistema.enums.TipoPoliza;
import com.utp.edu.sistema.model.Cliente;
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
public class Poliza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_poliza")
    private int idPoliza;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_poliza")
    private TipoPoliza tipoPoliza;

    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;
    
    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    private String aseguradora;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_poliza")
    private EstadoPoliza estadoPoliza;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

}
