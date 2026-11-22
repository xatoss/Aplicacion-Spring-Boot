package com.toni.tiendaapi.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.UUID;


@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ProductoNotFoundException extends ProductoException {

    public ProductoNotFoundException(Long id) {
        super("No existe el producto con el id: " + id);

    }
    public ProductoNotFoundException(UUID uuid) {
        super("No existe el producto con el id: " + uuid);
    }

}
