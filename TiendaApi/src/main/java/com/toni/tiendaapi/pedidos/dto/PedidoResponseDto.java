package com.toni.tiendaapi.pedidos.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoResponseDto {
    private String id;
    private ClienteDto cliente;
    private List<LineaPedidoResponseDto> lineasPedido;
    private Integer totalItems;
    private Double total;
    private LocalDateTime createdAt;
}
