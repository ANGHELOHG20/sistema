package com.utp.edu.sistema.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.utp.edu.sistema.enums.EstadoPoliza;
import com.utp.edu.sistema.enums.TipoPoliza;
import com.utp.edu.sistema.model.Poliza;
import com.utp.edu.sistema.service.PolizaService;

@Controller
@RequestMapping("/polizas")
public class PolizaController {

    @Autowired
    private PolizaService polizaService;

    @GetMapping
    public String listarPolizas(Model model){
        model.addAttribute("listaPolizas", polizaService.listarPolizas());
        return "polizas";
    }

    @GetMapping("/nuevaPoliza")
    public String formularioNuevaPoliza(Model model){
        model.addAttribute("poliza", new Poliza());
        model.addAttribute("tipoPoliza", TipoPoliza.values());
        model.addAttribute("estadoPoliza", EstadoPoliza.values());

        return "formulario_poliza";
    }

    @PostMapping("/crearPoliza")
    public String crearPoliza(@RequestBody Poliza poliza){
        polizaService.crearPoliza(poliza);
        return "Redirect:/polizas";
    }

    @GetMapping("/editarPoliza/{idPoliza}")
    public String editarPoliza(@PathVariable("idPoliza") Integer idPoliza, Model model) {
        Poliza poliza = polizaService.buscarPolizaPorId(idPoliza);
        model.addAttribute("poliza", poliza);
        model.addAttribute("tipoPoliza", TipoPoliza.values());
        model.addAttribute("estadoPoliza", EstadoPoliza.values());

        return "formulario_poliza";
    }

    @PostMapping("/actualizarPoliza/{idPoliza}")
    public String actualizarPoliza(@RequestBody Poliza poliza){
        polizaService.actualizarPoliza(poliza);
        return "Redirect:/polizas";
    }

    @GetMapping("/eliminarPoliza/{idPoliza}")
    public String eliminarPoliza(@PathVariable("idPoliza") Integer idPoliza){
        polizaService.eliminarPoliza(idPoliza);
        return "Redirect:/polizas";
    }
}
