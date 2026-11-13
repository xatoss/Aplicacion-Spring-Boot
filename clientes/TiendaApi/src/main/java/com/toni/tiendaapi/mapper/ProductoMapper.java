package com.toni.tiendaapi.mapper;


import com.toni.tiendaapi.dto.ProductoRequestDto;
import com.toni.tiendaapi.dto.ProductoResponseDto;
import com.toni.tiendaapi.dto.ProductoUpdateDto;
import com.toni.tiendaapi.model.Categoria;
import com.toni.tiendaapi.model.Producto;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class ProductoMapper {

    public ProductoResponseDto toResponse(Producto producto) {
        return new ProductoResponseDto(
                producto.getId(),
                producto.getMarca(),
                producto.getModelo(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getImagen(),
                producto.getCategoria().getNombre(),
                producto.getStock(),
                producto.getUuid()

        );

    }

    public List<ProductoResponseDto> toResponse(List<Producto> productos) {
        return productos.stream()
                .map(this::toResponse)
                .toList();
    }

    public Producto toModel(ProductoRequestDto dto) {
        Categoria categoria = new Categoria();
        categoria.setNombre(dto.getCategoria());
        Producto producto = new Producto();
        producto.setMarca(dto.getMarca());
        producto.setModelo(dto.getModelo());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setImagen(dto.getImagen());
        producto.setCategoria(categoria);
        producto.setStock(dto.getStock());

        return producto;
    }

    public Producto updateModel(Producto producto, ProductoUpdateDto dto) {

        Categoria categoria = new Categoria();
        categoria.setNombre(dto.getCategoria());

        if (dto.getCategoria() != null) {

            producto.setCategoria(categoria);
        }
        if (dto.getMarca() != null) {

            producto.setMarca(dto.getMarca());
        }
        if (dto.getModelo() != null) {

            producto.setModelo(dto.getModelo());
        }
        if (dto.getImagen() != null) {

            producto.setImagen(dto.getImagen());
        }
        if (dto.getDescripcion() != null) {

            producto.setDescripcion(dto.getDescripcion());
        }
        if (dto.getStock() != null) {

            producto.setStock(dto.getStock());
        }

        if (dto.getPrecio() != null) {

            producto.setPrecio(dto.getPrecio());
        }
        return producto;
    }

}
