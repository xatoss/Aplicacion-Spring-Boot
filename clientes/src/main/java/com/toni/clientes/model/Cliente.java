package com.toni.clientes.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column
    private String nombre;
    @Column
    private String apellidos;
    @Column
    private String category;
    @Column(name = "limite_credito")
    private float limiteCredito;
    @Column(name = "fecha_creacion")
    @CreationTimestamp
    private LocalDateTime creationDate;
}
