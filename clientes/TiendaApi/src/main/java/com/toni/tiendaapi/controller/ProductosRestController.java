package com.toni.tiendaapi.controller;

import java.util.List;

import com.toni.tiendaapi.model.Producto;
import com.toni.tiendaapi.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductosRestController {
    private final ProductoService productoService;

    public ProductosRestController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping("/productos")
    public ResponseEntity<List<Producto>> getAllProductos(@RequestParam(required = false) String categoria) {
        if (categoria == null) {
            return ResponseEntity.ok(productoService.findAll());
        }
        return ResponseEntity.ok(productoService.findByCategoria(categoria));
    }

    @GetMapping("/productos/{id}")
    public ResponseEntity<Producto> getProductoPorId(@PathVariable long id) {
        Producto producto = productoService.findById(id);
        if (producto == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(producto);
        }
    }

    @PostMapping("/productos")
    public ResponseEntity<Producto> saveProducto(@RequestBody Producto producto) {
        Producto productoGuardado = productoService.save(producto);

        // 201 Created: se ha creado un recurso nuevo. Se devuelve el producto
        // guardado para que el cliente conozca el id asignado por el servidor.

        return ResponseEntity.status(HttpStatus.CREATED).body(productoGuardado);
    }

    @PutMapping("/productos/{id}")
    public ResponseEntity<Producto> updateProduct(@PathVariable long id, @RequestBody Producto producto) {
        Producto productoExistente = productoService.findById(id);
        if (productoExistente == null) {
            return ResponseEntity.notFound().build();
        } else {

            // El id de la ruta manda sobre el que venga (o no) en el body.
            // uuid y createdAt no los envía el cliente: se conservan los del producto existente
            // para que PUT no los pierda al reemplazar el objeto completo.

            producto.setId(id);
            producto.setUuid(productoExistente.getUuid());
            producto.setCreatedAt(productoExistente.getCreatedAt());
            return ResponseEntity.ok(productoService.save(producto));
        }

    }

    @PatchMapping("/productos/{id}")
    public ResponseEntity<Producto> modifyProducto(@PathVariable long id, @RequestBody Producto producto) {
        Producto productoExistente = productoService.findById(id);

        // Actualización parcial: solo se copian al producto existente los campos
        // que el cliente ha enviado (los no enviados llegan como null).
        if (productoExistente == null) {
            return ResponseEntity.notFound().build();
        } else {
            if (producto.getCategoria() != null) {

                productoExistente.setCategoria(producto.getCategoria());
            }
            if (producto.getMarca() != null) {

                productoExistente.setMarca(producto.getMarca());
            }
            if (producto.getModelo() != null) {

                productoExistente.setModelo(producto.getModelo());
            }
            if (producto.getImagen() != null) {

                productoExistente.setImagen(producto.getImagen());
            }
            if (producto.getDescripcion() != null) {

                productoExistente.setDescripcion(producto.getDescripcion());
            }
            if (producto.getStock() != null) {

                productoExistente.setStock(producto.getStock());
            }

            // precio es double y no puede ser null: si no se envía llega como 0.
            // Como un precio real nunca es 0, se interpreta 0 como "no enviado".
            if (producto.getPrecio() != 0) {

                productoExistente.setPrecio(producto.getPrecio());
            }


            return ResponseEntity.ok(productoService.save(productoExistente));
        }


    }

    @DeleteMapping("/productos/{id}")
    public ResponseEntity<String> deleteProducto(@PathVariable long id) {
        // El enunciado pide un mensaje de éxito, por eso se devuelve 200 con texto
        // en lugar de 204 No Content (que, por definición de HTTP, no admite cuerpo).

        boolean productoBorrado = productoService.deleteById(id);

        if (!productoBorrado) {
            return ResponseEntity.notFound().build();

        }

        return ResponseEntity.ok("Producto borrado correctamente");

    }


}
