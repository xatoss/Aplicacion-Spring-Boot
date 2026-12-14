package com.toni.tiendaapi.pedidos.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClienteDto {

    @NotBlank(message = "El campo nombre completo no puede estar en blanco")
    private String nombreCompleto;

    @NotBlank(message = "El campo del correo electrónico no puede estar en blanco")
    @Email(message = "El formato del correo electrónico debe ser válido")
    private String email;

    @NotBlank(message = "El campo teléfono no puede estar en blanco")
    private String telefono;
    @Valid
    @NotNull(message = "La dirección es obligatoria")
    private DireccionDto direccion;
}
