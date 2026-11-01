package com.toni.tiendaapi.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor

public class ProductoRequestDto {

    @NotBlank(message = "El campo  marca no puede estar en blanco")
    private String marca;

    @NotBlank(message = "El campo modelo no puede estar en blanco")
    private String modelo;

    @NotBlank(message = "El campo descripción no puede estar en blanco")
    private String descripcion;

    @NotNull(message = "El campo precio es obligatorio")
    @Positive(message = "El campo precio debe ser positivo")
    private Double precio;

    @NotBlank(message = "El campo imagen no puede estar vacio")
    private String imagen;

    @NotBlank(message = "El campo categoria no puede estar en blanco")
    private String categoria;

    @NotNull(message = "El campo stock es obligatorio")
    @PositiveOrZero(message = "El campo stock no puede ser negativo")
    private Integer stock;


}
