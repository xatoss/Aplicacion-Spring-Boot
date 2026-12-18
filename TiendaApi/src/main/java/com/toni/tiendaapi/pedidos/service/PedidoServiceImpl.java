package com.toni.tiendaapi.pedidos.service;

import com.toni.tiendaapi.model.Producto;
import com.toni.tiendaapi.pedidos.exceptions.PedidoNotFoundException;
import com.toni.tiendaapi.pedidos.exceptions.StockInsuficienteException;
import com.toni.tiendaapi.pedidos.model.LineaPedido;
import com.toni.tiendaapi.pedidos.model.Pedido;
import com.toni.tiendaapi.pedidos.repository.PedidoRepository;
import com.toni.tiendaapi.service.ProductoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepositorio;
    private final ProductoService productoService;

    public PedidoServiceImpl(PedidoRepository pedidoRepositorio, ProductoService productoService) {
        this.pedidoRepositorio = pedidoRepositorio;
        this.productoService = productoService;
    }

    @Override
    public Page<Pedido> findAll(Pageable pageable) {
        return pedidoRepositorio.findAll(pageable);
    }

    @Override
    public Pedido findById(String id) {
        return pedidoRepositorio.findById(id).orElseThrow(() -> new PedidoNotFoundException(id));
    }

    @Override
    public Pedido save(Pedido pedido) {

        for (LineaPedido linea : pedido.getLineasPedido()) {
            Producto producto = productoService.findById(linea.getIdProducto());

            if (producto.getStock() < linea.getCantidad()) {
                throw new StockInsuficienteException(linea.getIdProducto(), linea.getCantidad(), producto.getStock());
            }

            linea.setPrecioProducto(producto.getPrecio());
            linea.setTotal(redondear(linea.getCantidad() * linea.getPrecioProducto()));
        }


        pedido.setTotal(redondear(pedido.getLineasPedido().stream().mapToDouble(LineaPedido::getTotal).sum()));
        pedido.setTotalItems(pedido.getLineasPedido().stream().mapToInt(LineaPedido::getCantidad).sum());

        for (LineaPedido linea : pedido.getLineasPedido()) {
            productoService.actualizarStock(linea.getIdProducto(), -linea.getCantidad());
        }

        return pedidoRepositorio.save(pedido);
    }

    private double redondear(double valor) {
        return Math.round(valor * 100) / 100.00;
    }

    @Override
    public Pedido update(String id, Pedido pedido) {
        Pedido existente = findById(id);

        for (LineaPedido linea : existente.getLineasPedido()) {
            productoService.actualizarStock(linea.getIdProducto(), linea.getCantidad());
        }
        pedido.setId(existente.getId());
        pedido.setCreatedAt(existente.getCreatedAt());
        try {
            return save(pedido);

        } catch (RuntimeException e) {
            for (LineaPedido linea : existente.getLineasPedido()) {
                productoService.actualizarStock(linea.getIdProducto(), -linea.getCantidad());
            }
            throw e;
        }

    }

    @Override
    public void deleteById(String id) {
        Pedido pedido = findById(id);
        for (LineaPedido linea : pedido.getLineasPedido()) {
            productoService.actualizarStock(linea.getIdProducto(), linea.getCantidad());
        }

        pedidoRepositorio.deleteById(id);

    }
}
