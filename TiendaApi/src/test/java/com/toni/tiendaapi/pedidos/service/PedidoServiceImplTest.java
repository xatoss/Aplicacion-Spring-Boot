package com.toni.tiendaapi.pedidos.service;

import com.toni.tiendaapi.model.Producto;
import com.toni.tiendaapi.pedidos.exceptions.PedidoNotFoundException;
import com.toni.tiendaapi.pedidos.exceptions.StockInsuficienteException;
import com.toni.tiendaapi.pedidos.model.LineaPedido;
import com.toni.tiendaapi.pedidos.model.Pedido;
import com.toni.tiendaapi.pedidos.repository.PedidoRepository;
import com.toni.tiendaapi.service.ProductoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PedidoServiceImplTest {

    @Mock
    private PedidoRepository pedidoRepository;
    @Mock
    private ProductoService productoService;

    @InjectMocks
    private PedidoServiceImpl pedidoService;

    @Test
    void findById_cuandoExiste_devuelvePedido() {

        //Given
        Pedido pedido = new Pedido();
        pedido.setId("abc");
        when(pedidoRepository.findById("abc")).thenReturn(Optional.of(pedido));

        //When
        Pedido resultado = pedidoService.findById("abc");

        //Then
        assertEquals("abc", resultado.getId());


    }

    @Test
    void findById_cuandoNoExiste_LanzaExcepcion() {
        String id = "noExiste";
        //Given
        when(pedidoRepository.findById(id)).thenReturn(Optional.empty());
        //When+then
        assertThrows(PedidoNotFoundException.class, () -> pedidoService.findById(id));
    }

    @Test
    void save_conStockSuficiente_descuentaYGuarda() {

        //Given
        Producto producto = new Producto();
        producto.setStock(10);
        producto.setPrecio(15.99);

        LineaPedido linea = new LineaPedido();
        linea.setIdProducto(1L);
        linea.setCantidad(2);

        Pedido pedido = new Pedido();

        when(productoService.findById(1L)).thenReturn(producto);
        when(pedidoRepository.save(any(Pedido.class))).thenAnswer(inv -> inv.getArgument(0));
        pedido.setLineasPedido(new ArrayList<>(List.of(linea)));
        //When
        Pedido resultado = pedidoService.save(pedido);

        //Then
        assertEquals(2, resultado.getTotalItems());
        assertEquals(31.98, resultado.getTotal());
        verify(productoService).actualizarStock(1L, -2);
        verify(pedidoRepository).save(pedido);
    }

    @Test
    void save_sinStock_lanzaExcepcionYNoModificaNada() {
        //Given
        Producto producto = new Producto();
        producto.setStock(1);

        Pedido pedido = new Pedido();

        LineaPedido linea = new LineaPedido();
        linea.setIdProducto(1L);
        linea.setCantidad(5);
        pedido.setLineasPedido(new ArrayList<>(List.of(linea)));

        when(productoService.findById(1L)).thenReturn(producto);

        //When+Then
        assertThrows(StockInsuficienteException.class, () -> pedidoService.save(pedido));

        //Then
        verify(productoService, never()).actualizarStock(anyLong(), anyInt());
        verify(pedidoRepository, never()).save(any(Pedido.class));
    }
    @Test
    void deleteById_reponeStockYBorra(){
        //Given
        String id="abc";
        LineaPedido linea= new LineaPedido();
        linea.setIdProducto(1L);
        linea.setCantidad(2);

        Pedido pedido= new Pedido();
        pedido.setLineasPedido( new ArrayList<>(List.of(linea)));
        when(pedidoRepository.findById(id)).thenReturn(Optional.of(pedido));

        //When
        pedidoService.deleteById(id);

        //Then

        verify(productoService).actualizarStock(1L,2);
        verify(pedidoRepository).deleteById(id);

    }
}