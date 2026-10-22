package com.toni.tiendaapi.service;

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
    public boolean deleteById(long id) {
        return productoRepository.deleteById(id);
    }

    @Override
    public Producto findById(long id) {
        return productoRepository.findById(id);
    }

    @Override
    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    @Override
    public List<Producto> findByCategoria(String categoria) {
        return productoRepository.findByCategoria(categoria);
    }
}
