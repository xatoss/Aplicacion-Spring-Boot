package com.toni.tiendaapi.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;
import com.toni.tiendaapi.dto.ProductoRequestDto;
import com.toni.tiendaapi.dto.ProductoResponseDto;
import com.toni.tiendaapi.dto.ProductoUpdateDto;
import com.toni.tiendaapi.mapper.ProductoMapper;
import com.toni.tiendaapi.model.Producto;
import com.toni.tiendaapi.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductosRestController {
    private final ProductoService productoService;
    private final ProductoMapper productoMapper;

    public ProductosRestController(ProductoService productoService, ProductoMapper productoMapper) {
        this.productoService = productoService;
        this.productoMapper = productoMapper;
    }

    @GetMapping("/productos")
    public ResponseEntity<List<ProductoResponseDto>> getAllProductos( @RequestParam(required = false) String categoria) {

        if (categoria == null) {
            return ResponseEntity.ok(productoMapper.toResponse(productoService.findAll()));
        }
        return ResponseEntity.ok(productoMapper.toResponse(productoService.findByCategoria(categoria)));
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
    public ResponseEntity<ProductoResponseDto> updateProduct(  @PathVariable long id, @Valid @RequestBody ProductoRequestDto dto) {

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


    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> handleValidationExceptions(
            MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return errors;
    }
}
