package com.toni.tiendaapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoRequestDto {

    private String marca;
    private String modelo;
    private String descripcion;
    private Double precio;
    private String imagen;
    private String categoria;
    private Integer stock;


}
