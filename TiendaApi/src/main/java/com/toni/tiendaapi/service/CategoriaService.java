package com.toni.tiendaapi.service;

import com.toni.tiendaapi.model.Categoria;

import java.util.List;

public interface CategoriaService {

    List<Categoria> findAll();

    void deleteById(Long id);

    Categoria save(Categoria categoria);

    Categoria findById(Long id);

    Categoria update(Long id, Categoria categoria);

    Categoria findByNombre(String nombre);

}
