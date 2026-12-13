package com.toni.tiendaapi.pedidos.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Direccion {

    private String calle;
    private String numero;
    private String ciudad;
    private String provincia;
    private String pais;
    private String codigoPostal;
}
