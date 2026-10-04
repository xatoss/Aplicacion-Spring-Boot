package com.toni.clientes.service;

import com.toni.clientes.model.Cliente;
import com.toni.clientes.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Override
    public Set<Cliente> findAllClientes() {


        return clienteRepository.findAll();
    }

    @Override
    public Cliente saveClientes(Cliente cliente) {


        return clienteRepository.save(cliente);
    }

    @Override
    public void deleteClienteById(long id) {

        clienteRepository.deleteById(id);

    }

    @Override
    public Cliente buscarClientePorId(long id) {


        return clienteRepository.findById(id).orElse(new Cliente());
    }




}
