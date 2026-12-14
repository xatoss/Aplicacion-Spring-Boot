package com.toni.tiendaapi.pedidos.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LineaPedidoResponseDto {
    private Long idProducto;

    private Integer cantidad;

    private Double precioProducto;

    private Double total;
}
