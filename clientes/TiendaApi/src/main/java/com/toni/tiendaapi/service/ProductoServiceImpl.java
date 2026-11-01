package com.toni.tiendaapi.service;


import com.toni.tiendaapi.exceptions.ProductoNotFoundException;
import com.toni.tiendaapi.model.Producto;


import com.toni.tiendaapi.repository.ProductoRepository;

import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }


    @Override
    public Producto save(Producto producto) {
        return productoRepository.save(producto);
    }

    @Override
    public void deleteById(long id) {

        boolean borrado = productoRepository.deleteById(id);
        if (!borrado) {
            throw new ProductoNotFoundException(id);
        }

    }

    @Override
    public Producto findById(long id) {
        Producto producto = productoRepository.findById(id);
        if (producto == null) {

            throw new ProductoNotFoundException(id);
        }

        return producto;
    }

    @Override
    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    @Override
    public List<Producto> findByCategoria(String categoria) {
        return productoRepository.findByCategoria(categoria);
    }

    @Override
    public Producto update(long id, Producto producto) {
        Producto productoExistente = findById(id);
        producto.setId(id);
        producto.setUuid(productoExistente.getUuid());
        producto.setCreatedAt(productoExistente.getCreatedAt());
        return save(producto);
    }
}
