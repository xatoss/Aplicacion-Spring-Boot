package com.toni.tiendaapi.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Producto {
    private long id;
    private String marca;
    private String modelo;
    private String descripcion;
    private double precio;
    private String imagen;
    private String categoria;

    // Integer (no int) para que pueda ser null: así PATCH distingue
    // "stock no enviado" (null) de "stock puesto a 0" (producto agotado).
    // No tiene valor por defecto a propósito, para que siga siendo null si no se envía.
    private Integer stock;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
    private UUID uuid= UUID.randomUUID() ;



}
