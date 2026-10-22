package com.toni.tiendaapi.repository;

import com.toni.tiendaapi.model.Producto;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Repository;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Repository
public class ProductoRepository {

    private final List<Producto> productos = new ArrayList<>();
    private long siguienteId = 1;


    public ProductoRepository() {


        productos.add(new Producto(
                1L,
                "Funko",
                "Mickey Mouse",
                "Figura Funko Pop de Mickey Mouse",
                15.99,
                "mickey.jpg",
                "disney",
                10,
                LocalDateTime.now(),
                LocalDateTime.now(),
                UUID.randomUUID()

        ));
        productos.add(new Producto(
                2L,
                "Funko",
                "Dark Vader",
                "Figura Funko Dark vader",
                18.50,
                "dark_vader.jpg",
                "star wars",
                5,
                LocalDateTime.now(),
                LocalDateTime.now(),
                UUID.randomUUID()

        ));
        productos.add(new Producto(
                3L,
                "Funko",
                "Elsa",
                "Figura Funko Pop de Elsa",
                16.99,
                "elsa.jpg",
                "disney",
                8,
                LocalDateTime.now(),
                LocalDateTime.now(),
                UUID.randomUUID()

        ));
        productos.add(new Producto(
                4L,
                "Funko",
                "Yoda",
                "Figura Funko Pop de Yoda",
                19.99,
                "yoda.jpg",
                "star wars",
                3,
                LocalDateTime.now(),
                LocalDateTime.now(),
                UUID.randomUUID()

        ));
        productos.add(new Producto(
                5L,
                "Funko",
                "Woody",
                "Figura Funko Pop de Woody",
                14.50,
                "woody.jpg",
                "disney",
                12,
                LocalDateTime.now(),
                LocalDateTime.now(),
                UUID.randomUUID()

        ));
        productos.add(new Producto(
                6L,
                "Funko",
                "Chewbacca",
                "Figura Funko Pop de chewbacca",
                20,
                "chewbacca.jpg",
                "star wars",
                6,
                LocalDateTime.now(),
                LocalDateTime.now(),
                UUID.randomUUID()

        ));
        siguienteId = 7L;

    }

    public List<Producto> findAll() {


        return new ArrayList<>(productos);
    }

    public List<Producto> findByCategoria(String categoria) {
        List<Producto> categorias = new ArrayList<>();
        productos.forEach(producto -> {
            if (producto.getCategoria().equalsIgnoreCase(categoria)) {
                categorias.add(producto);

            }
        });
        return categorias;

    }

    public Producto findById(long id) {

        for (Producto producto : productos) {
            if (producto.getId() == id) {
                return producto;
            }
        }
        return null;
    }

    public Producto save( Producto producto) {
        if ((findById(producto.getId()) == null)) {

            // Campos gestionados por el servidor: se asignan aquí y no se confía en el JSON,
            // porque Jackson 3 construye el objeto con el constructor completo y los deja a null.
            producto.setId(siguienteId);
            siguienteId++;
            producto.setUpdatedAt(LocalDateTime.now());
            producto.setCreatedAt(LocalDateTime.now());
            producto.setUuid(UUID.randomUUID());
            productos.add(producto);
            return producto;
        } else {
            for (int i = 0; i < productos.size(); i++) {

                if (productos.get(i).getId() == producto.getId()) {

                    productos.set(i, producto);
                    producto.setUpdatedAt(LocalDateTime.now());
                    break;

                }

            }

        }
        return producto;

    }

    public boolean deleteById(long id) {

        for (int i = 0; i < productos.size(); i++) {

            if (productos.get(i).getId() == id) {

                productos.remove(i);

                return true;

            }

        }
        return false;
    }
}