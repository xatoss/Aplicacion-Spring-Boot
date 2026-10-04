package com.toni.clientes.repository;

import com.toni.clientes.model.Cliente;
import org.jspecify.annotations.NullUnmarked;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface ClienteRepository extends CrudRepository<Cliente, Long> {
    @NullUnmarked
    Set<Cliente> findAll();

    Cliente findByNombre(String nombre);

    Set<Cliente> findByNombreAndLimiteCredito(String nombre, float limiteCredito);

    Set<Cliente> findByCategory(String category);
}
