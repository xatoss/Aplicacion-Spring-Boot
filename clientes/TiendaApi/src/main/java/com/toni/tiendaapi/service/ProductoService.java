package com.toni.tiendaapi.service;

import com.toni.tiendaapi.model.Producto;

import java.util.List;

public interface ProductoService {

    Producto save(Producto producto);

    void deleteById(long id);

    Producto findById(long id);

    List<Producto> findAll();

    List<Producto> findByCategoria(String categoria);

    Producto update(long id, Producto producto);

}
