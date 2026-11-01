package com.toni.tiendaapi.service;


import com.toni.tiendaapi.exceptions.ProductoNotFoundException;
import com.toni.tiendaapi.model.Producto;


import com.toni.tiendaapi.repository.ProductoRepository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;


import java.util.List;

@Service


@CacheConfig(cacheNames = {"productos"})
@Slf4j
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }


    @Override
    @CachePut(key = "#result.id")
    public Producto save(Producto producto) {
        return productoRepository.save(producto);
    }

    @Override
    @CacheEvict(key = "#id")
    public void deleteById(long id) {

        boolean borrado = productoRepository.deleteById(id);
        if (!borrado) {
            throw new ProductoNotFoundException(id);
        }

    }

    @Override
    @Cacheable(key = "#id")
    public Producto findById(long id) {
        log.info("findById: buscando el producto {} en el repositorio", id);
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
    @CachePut(key = "#result.id")
    public Producto update(long id, Producto producto) {
        Producto productoExistente = findById(id);
        producto.setId(id);
        producto.setUuid(productoExistente.getUuid());
        producto.setCreatedAt(productoExistente.getCreatedAt());
        return save(producto);
    }
}


