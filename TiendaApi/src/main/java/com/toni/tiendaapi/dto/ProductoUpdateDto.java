package com.toni.tiendaapi.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoUpdateDto {
    @Pattern(regexp = ".*\\S.*", message = "La marca no puede estar vacía")
    private String marca;
    @Pattern(regexp = ".*\\S.*", message = "El modelo no puede estar vacío")
    private String modelo;
    @Pattern(regexp = ".*\\S.*", message = "La descripción no puede estar vacía")
    private String descripcion;
    @Positive(message = "El precio debe de ser positivo")
    private Double precio;
    @Pattern(regexp = ".*\\S.*", message = "La imagen no puede estar vacía")
    private String imagen;
    @Pattern(regexp = ".*\\S.*", message = "La categoria no puede estar vacía")
    private String categoria;
    @PositiveOrZero(message = "El precio debe ser positivo o 0")
    private Integer stock;
}
