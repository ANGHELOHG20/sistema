package com.utp.edu.sistema.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.utp.edu.sistema.model.Cliente;
import com.utp.edu.sistema.repository.ClienteRepository;
import com.utp.edu.sistema.service.ClienteService;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Override
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    @Override
    public void crearCliente(Cliente cliente) {
        clienteRepository.save(cliente);
    }

    @Override
    public Cliente buscarClientePorId(Integer idCliente) {
        return clienteRepository.findById(idCliente)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    @Override
    public void eliminarCliente(Integer idCliente) {

        Cliente cliente = clienteRepository.findById(idCliente)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        clienteRepository.delete(cliente);
    }

    @Override
    public void actualizarCliente(Cliente cliente) {
        Cliente clienteExiste = clienteRepository.findById(cliente.getIdCliente())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        clienteExiste.setTipoCliente(cliente.getTipoCliente());
        clienteExiste.setNombre(cliente.getNombre());
        clienteExiste.setApellidos(cliente.getApellidos());
        clienteExiste.setDni(cliente.getDni());
        clienteExiste.setCorreo(cliente.getCorreo());
        clienteExiste.setTelefono(cliente.getTelefono());
        clienteExiste.setRuc(cliente.getRuc());
        clienteExiste.setRazonSocial(cliente.getRazonSocial());

        clienteRepository.save(clienteExiste);
    }

}
