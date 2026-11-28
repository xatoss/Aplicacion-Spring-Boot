package com.toni.tiendaapi.controller;

import com.toni.tiendaapi.dto.*;
import com.toni.tiendaapi.mapper.ProductoMapper;
import com.toni.tiendaapi.model.Producto;
import com.toni.tiendaapi.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class ProductosRestController {
    private final ProductoService productoService;
    private final ProductoMapper productoMapper;

    public ProductosRestController(ProductoService productoService, ProductoMapper productoMapper) {
        this.productoService = productoService;
        this.productoMapper = productoMapper;
    }

    @GetMapping("/productos")
    public ResponseEntity<PageResponseDto<ProductoResponseDto>> getAllProductos(
            @RequestParam Optional<String> marca,
            @RequestParam Optional<String> categoria,
            @RequestParam Optional<Double> precioMax,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction

    ) {

        Sort sort = direction.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Producto> pageProductos = productoService.findAll(marca, categoria, precioMax, pageable);
        Page<ProductoResponseDto> pageDto = pageProductos.map(productoMapper::toResponse);
        return ResponseEntity.ok(PageResponseDto.of(pageDto));

    }


    @GetMapping("/productos/{id}")
    public ResponseEntity<ProductoResponseDto> getProductoPorId(@PathVariable long id) {
        Producto producto = productoService.findById(id);

        return ResponseEntity.ok(productoMapper.toResponse(producto));

    }


    @PostMapping("/productos")
    public ResponseEntity<ProductoResponseDto> saveProducto(@Valid @RequestBody ProductoRequestDto dto) {

        Producto productoGuardado = productoService.save(productoMapper.toModel(dto));

        return ResponseEntity.status(HttpStatus.CREATED).body(productoMapper.toResponse(productoGuardado));
    }

    @PutMapping("/productos/{id}")
    public ResponseEntity<ProductoResponseDto> updateProduct(@PathVariable long id, @Valid @RequestBody ProductoRequestDto dto) {

        Producto productoGuardado = productoService.update(id, productoMapper.toModel(dto));


        return ResponseEntity.ok(productoMapper.toResponse(productoGuardado));


    }

    @PatchMapping("/productos/{id}")
    public ResponseEntity<ProductoResponseDto> modifyProducto(@PathVariable long id, @Valid @RequestBody ProductoUpdateDto dto) {
        Producto productoExistente = productoService.findById(id);
        Producto productoModificado = productoMapper.updateModel(productoExistente, dto);


        return ResponseEntity.ok(productoMapper.toResponse(productoService.save(productoModificado)));


    }

    @DeleteMapping("/productos/{id}")
    public ResponseEntity<String> deleteProducto(@PathVariable long id) {
        // El enunciado pide un mensaje de éxito, por eso se devuelve 200 con texto
        // en lugar de 204 No Content (que, por definición de HTTP, no admite cuerpo).
        // Si el producto no existe, deleteById lanza ProductoNotFoundException (404).
        productoService.deleteById(id);
        return ResponseEntity.ok("Producto borrado correctamente");
    }


}
