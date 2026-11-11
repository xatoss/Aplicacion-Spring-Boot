package com.toni.tiendaapi.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class CategoriaConflictException extends CategoriaException {
    public CategoriaConflictException(String nombre) {
        super("Ya existe una categoria con este nombre: " + nombre);

    }
}
