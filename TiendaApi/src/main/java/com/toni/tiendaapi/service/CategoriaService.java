package com.toni.tiendaapi.service;

import com.toni.tiendaapi.model.Categoria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoriaService {

    Page<Categoria> findAll(Pageable pageable);

    void deleteById(Long id);

    Categoria save(Categoria categoria);

    Categoria findById(Long id);

    Categoria update(Long id, Categoria categoria);

    Categoria findByNombre(String nombre);

}
