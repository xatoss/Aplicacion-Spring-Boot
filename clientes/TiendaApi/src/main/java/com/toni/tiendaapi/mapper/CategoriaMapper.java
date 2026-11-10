package com.toni.tiendaapi.mapper;

import com.toni.tiendaapi.dto.CategoriaRequestDto;
import com.toni.tiendaapi.dto.CategoriaResponseDto;
import com.toni.tiendaapi.model.Categoria;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class CategoriaMapper {

    public CategoriaResponseDto toResponse(Categoria categoria) {
        return new CategoriaResponseDto(
                categoria.getId(),
                categoria.getNombre()

        );
    }

    public List<CategoriaResponseDto> toResponse(List<Categoria> categorias) {
        return categorias.stream()
                .map(this::toResponse)
                .toList();
    }

    public Categoria toModel(CategoriaRequestDto dto) {
        Categoria categoria = new Categoria();
        categoria.setNombre(dto.getNombre());

        return categoria;
    }
}
