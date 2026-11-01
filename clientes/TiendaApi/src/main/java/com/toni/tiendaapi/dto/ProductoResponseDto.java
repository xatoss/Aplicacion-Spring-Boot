package com.toni.tiendaapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoResponseDto {


    private Long id;
    private String marca;
    private String modelo;
    private String descripcion;
    private Double precio;
    private String imagen;
    private String categoria;
    private Integer stock;
    private UUID uuid;

}
