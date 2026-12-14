package com.toni.tiendaapi.pedidos.dto;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PedidoRequestDto {

    @NotNull(message = "Los campos del cliente son obligatorios")
    @Valid
    private ClienteDto cliente;

    @NotEmpty(message = "El pedido debe tener al menos un artículo")
    private List<@Valid LineaPedidoRequestDto> lineasPedido;

}
