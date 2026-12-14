package com.toni.tiendaapi.pedidos.mapper;

import com.toni.tiendaapi.pedidos.dto.*;
import com.toni.tiendaapi.pedidos.model.Cliente;
import com.toni.tiendaapi.pedidos.model.Direccion;
import com.toni.tiendaapi.pedidos.model.LineaPedido;
import com.toni.tiendaapi.pedidos.model.Pedido;
import org.springframework.stereotype.Component;

@Component
public class PedidoMapper {

    public Pedido toModel(PedidoRequestDto dto) {
        Pedido pedido = new Pedido();

        pedido.setCliente(toModel(dto.getCliente()));
        pedido.setLineasPedido(dto.getLineasPedido().stream().map(this::toModel).toList());

        return pedido;

    }

    public LineaPedido toModel(LineaPedidoRequestDto dto) {

        LineaPedido lineaPedido = new LineaPedido();
        lineaPedido.setIdProducto(dto.getIdProducto());
        lineaPedido.setCantidad(dto.getCantidad());


        return lineaPedido;

    }

    public Cliente toModel(ClienteDto dto) {
        Cliente cliente = new Cliente();

        cliente.setNombreCompleto(dto.getNombreCompleto());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefono(dto.getTelefono());
        cliente.setDireccion(toModel(dto.getDireccion()));

        return cliente;
    }


    public Direccion toModel(DireccionDto dto) {
        Direccion direccion = new Direccion();
        direccion.setCalle(dto.getCalle());
        direccion.setNumero(dto.getNumero());
        direccion.setCiudad(dto.getCiudad());
        direccion.setProvincia(dto.getProvincia());
        direccion.setPais(dto.getPais());
        direccion.setCodigoPostal(dto.getCodigoPostal());
        return direccion;
    }

    public PedidoRequestDto toResponse(Pedido pedido) {
        return null;


    }
}
