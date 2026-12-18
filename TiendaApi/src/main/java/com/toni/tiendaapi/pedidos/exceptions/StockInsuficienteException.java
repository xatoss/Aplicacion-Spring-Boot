package com.toni.tiendaapi.pedidos.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException(Long id, Integer variacion, Integer disponible) {
        super("Stock insuficiente para el producto: " + id + " solicitadas: " + variacion + " Disponible: " + disponible);
    }
}
