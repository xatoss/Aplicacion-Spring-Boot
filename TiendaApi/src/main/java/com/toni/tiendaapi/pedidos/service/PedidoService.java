package com.toni.tiendaapi.pedidos.service;

import com.toni.tiendaapi.pedidos.model.Pedido;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PedidoService {
    Page<Pedido> findAll(Pageable pageable);

    Pedido findById(String id);

    Pedido save(Pedido pedido);

    Pedido update(String id, Pedido pedido);

    void deleteById(String id);
}
