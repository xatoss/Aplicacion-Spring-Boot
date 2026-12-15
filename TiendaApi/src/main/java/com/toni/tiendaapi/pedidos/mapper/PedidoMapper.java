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

    public PedidoResponseDto toResponse(Pedido pedido) {

        return new PedidoResponseDto(
                pedido.getId(),
                toDto(pedido.getCliente()),
                pedido.getLineasPedido().stream().map(this::toDto).toList(),
                pedido.getTotalItems(),
                pedido.getTotal(),
                pedido.getCreatedAt()

        );

    }

    public LineaPedidoResponseDto toDto(LineaPedido lineaPedido) {

        return new LineaPedidoResponseDto(
                lineaPedido.getIdProducto(),
                lineaPedido.getCantidad(),
                lineaPedido.getPrecioProducto(),
                lineaPedido.getTotal()


        );
    }

    public ClienteDto toDto(Cliente cliente) {

        return new ClienteDto(
                cliente.getNombreCompleto(),
                cliente.getEmail(),
                cliente.getTelefono(),
                toDto(cliente.getDireccion())
        );
    }

    public DireccionDto toDto(Direccion direccion) {
        return new DireccionDto(
                direccion.getCalle(),
                direccion.getNumero(),
                direccion.getCiudad(),
                direccion.getProvincia(),
                direccion.getPais(),
                direccion.getCodigoPostal()
        );
    }
}
