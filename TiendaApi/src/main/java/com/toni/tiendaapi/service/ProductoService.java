package com.toni.tiendaapi.service;

import com.toni.tiendaapi.model.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ProductoService {

    Producto save(Producto producto);

    void deleteById(long id);

    Producto findById(long id);


    Producto update(long id, Producto producto);

    Page<Producto> findAll(Optional<String> marca, Optional<String> categoria, Optional<Double> precioMax, Pageable pageable);

    Producto actualizarStock(Long id, Integer variacion);
}
