package com.toni.tiendaapi.pedidos.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class LineaPedido {

    private Long idProducto;
    private Integer cantidad;
    private Double precioProducto;
    private Double total;


}
