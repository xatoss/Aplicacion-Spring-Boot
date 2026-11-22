package com.toni.tiendaapi.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class ProductoBadRequestException extends ProductoException{

    public ProductoBadRequestException(String message) {

        super(message);

}






}
