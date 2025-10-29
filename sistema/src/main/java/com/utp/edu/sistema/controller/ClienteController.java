package com.utp.edu.sistema.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.utp.edu.sistema.enums.TipoCliente;
import com.utp.edu.sistema.model.Cliente;
import com.utp.edu.sistema.service.ClienteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public String listarClientes(Model model) {
        model.addAttribute("listaClientes", clienteService.listarClientes());
        return "clientes";
    }

    @GetMapping("/nuevoCliente")
    public String formularioNuevoCliente(Model model){
        model.addAttribute("cliente", new Cliente());
        model.addAttribute("tiposCliente", TipoCliente.values());
        return "formulario_cliente";
    }

    @PostMapping("/crearCliente")
    public String crearCliente(@ModelAttribute Cliente cliente){
        clienteService.crearCliente(cliente);
        return "redirect:/clientes";
    }

    @GetMapping("/editarCliente/{idCliente}")
    public String editarCliente(@PathVariable("idCliente") Integer idCliente, Model model) {
        Cliente cliente = clienteService.buscarClientePorId(idCliente);
        model.addAttribute("cliente", cliente);
        model.addAttribute("tiposCliente", TipoCliente.values());
        return "formulario_cliente";
    }

    @PostMapping("/actualizarCliente")
    public String actualizarCliente(@ModelAttribute Cliente cliente){
        clienteService.actualizarCliente(cliente);
        return "redirect:/clientes";
    }

    @GetMapping("/eliminarCliente/{idCliente}")
    public String eliminarCliente(@PathVariable("idCliente") Integer idCLiente) {
        clienteService.eliminarCliente(idCLiente);
        return  "redirect:/clientes";
    }
    
    



}
