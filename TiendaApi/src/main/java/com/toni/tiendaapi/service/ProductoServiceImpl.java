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
    private final CategoriaService categoriaService;


    public ProductoServiceImpl(ProductoRepository productoRepository, CategoriaService categoriaService) {
        this.productoRepository = productoRepository;
        this.categoriaService = categoriaService;
    }


    @Override
    @CachePut(key = "#result.id")
    public Producto save(Producto producto) {

        producto.setCategoria(categoriaService.findByNombre(producto.getCategoria().getNombre()));
        return productoRepository.save(producto);
    }

    @Override
    @CacheEvict(key = "#id")
    public void deleteById(long id) {
        if (!productoRepository.existsById(id)) {
            throw new ProductoNotFoundException(id);
        }
        productoRepository.deleteById(id);
    }

    @Override
    @Cacheable(key = "#id")
    public Producto findById(long id) {
        log.info("findById: buscando el producto {} en el repositorio", id);
        return productoRepository.findById(id).orElseThrow(() -> new ProductoNotFoundException(id));


    }

    @Override
    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    @Override
    public List<Producto> findByCategoria(String categoria) {
        return productoRepository.findByCategoriaNombreIgnoreCase(categoria);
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


