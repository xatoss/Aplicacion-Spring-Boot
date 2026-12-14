package com.toni.tiendaapi.pedidos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DireccionDto {

    @NotBlank(message = "El campo calle no puede estar en blanco")
    private String calle;

    @NotBlank(message = "El campo número no puede estar en blanco")
    private String numero;

    @NotBlank(message = "El campo ciudad no puede estar en blanco")
    private String ciudad;

    @NotBlank(message = "El campo provincia no puede estar en blanco")
    private String provincia;

    @NotBlank(message = "El campo país no puede estar en blanco")
    private String pais;

    @NotBlank(message = "El campo código postal no puede estar en blanco")
    @Pattern(regexp = "\\d{5}", message = "El código postal debe ser de 5 cifras")
    private String codigoPostal;
}
