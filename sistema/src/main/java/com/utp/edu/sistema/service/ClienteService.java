package com.utp.edu.sistema.service;

import java.util.List;

import com.utp.edu.sistema.model.Cliente;

public interface ClienteService {
    
    public List<Cliente> listarClientes();
    public void crearCliente(Cliente cliente);
    public Cliente buscarClientePorId(Integer idCliente);
    public void eliminarCliente(Integer idCliente);
    public void actualizarCliente(Cliente cliente);
}
