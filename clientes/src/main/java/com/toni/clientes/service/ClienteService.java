package com.toni.clientes.service;

import com.toni.clientes.model.Cliente;

import java.util.Set;

public interface ClienteService {
    Set<Cliente> findAllClientes();

    Cliente saveClientes(Cliente cliente);

    void deleteClienteById( long id);

    Cliente buscarClientePorId(long id);


}
