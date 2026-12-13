package com.toni.tiendaapi.pedidos.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Cliente {

    private String nombreCompleto;
    private String email;
    private String telefono;
    private Direccion direccion;
}
