package com.toni.tiendaapi.pedidos.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "pedidos")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Pedido {


    @Id
    private String id;
    private Cliente cliente;
    private List<LineaPedido> lineasPedidos;
    private Integer totalItems;
    private Double total;
    @CreatedDate
    private LocalDateTime createdAt;
    @LastModifiedDate
    private LocalDateTime updatedAt;
}
