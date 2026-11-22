package com.toni.tiendaapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoriaRequestDto {

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size( max = 50 ,message = "El nombre no puede ser más de 50 caractéres")
    private String nombre;





}
