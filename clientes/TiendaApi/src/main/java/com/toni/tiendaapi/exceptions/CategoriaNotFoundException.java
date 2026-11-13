package com.toni.tiendaapi.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class CategoriaNotFoundException extends CategoriaException {

    public CategoriaNotFoundException(Long id) {
        super("Categoria no encontrada con el id: " + id);
    }

    public CategoriaNotFoundException(String nombre) {
        super("Categoria no encontrada con el nombre: " + nombre);
    }
}
