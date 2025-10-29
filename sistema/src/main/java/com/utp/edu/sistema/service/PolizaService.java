package com.utp.edu.sistema.service;

import java.util.List;

import com.utp.edu.sistema.model.Poliza;

public interface PolizaService {

    public List<Poliza> listarPolizas();

    public void crearPoliza(Poliza poliza);

    public Poliza buscarPolizaPorId(Integer idPoliza);

    public void actualizarPoliza(Poliza poliza);

    public void eliminarPoliza(Integer idPoliza);

}
