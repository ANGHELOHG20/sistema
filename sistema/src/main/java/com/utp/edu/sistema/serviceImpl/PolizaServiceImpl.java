package com.utp.edu.sistema.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.utp.edu.sistema.model.Poliza;
import com.utp.edu.sistema.repository.PolizaRepository;
import com.utp.edu.sistema.service.PolizaService;

@Service
public class PolizaServiceImpl implements PolizaService {

    @Autowired
    private PolizaRepository polizaRepository;

    @Override
    public List<Poliza> listarPolizas() {
        return polizaRepository.findAll();
    }

    @Override
    public void crearPoliza(Poliza poliza) {
        polizaRepository.save(poliza);
    }

    @Override
    public Poliza buscarPolizaPorId(Integer idPoliza) {
        return polizaRepository.findById(idPoliza)
        .orElseThrow(()-> new RuntimeException("Poliza no encontrada"));
    }

    @Override
    public void actualizarPoliza(Poliza poliza) {
        Poliza polizaExiste = polizaRepository.findById(poliza.getIdPoliza())
        .orElseThrow(()-> new RuntimeException("Poliza no encontrada"));

        polizaExiste.setTipoPoliza(poliza.getTipoPoliza());
        polizaExiste.setFechaInicio(poliza.getFechaInicio());
        polizaExiste.setFechaFin(poliza.getFechaFin());
        polizaExiste.setAseguradora(poliza.getAseguradora());
        polizaExiste.setEstadoPoliza(poliza.getEstadoPoliza());

        polizaRepository.save(polizaExiste);
    }

    @Override
    public void eliminarPoliza(Integer idPoliza) {
        Poliza poliza = polizaRepository.findById(idPoliza)
        .orElseThrow(() -> new RuntimeException("Poliza no existe"));

        polizaRepository.delete(poliza);
    }
}
