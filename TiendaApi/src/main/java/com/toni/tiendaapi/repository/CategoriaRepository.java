package com.toni.tiendaapi.repository;

import com.toni.tiendaapi.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {


    @Modifying
    @Query("UPDATE Categoria c SET c.isDeleted = true, c.updatedAt = CURRENT_TIMESTAMP WHERE c.id = :id")
    void softDeleteById(@Param("id") Long id);


    List<Categoria> findByIsDeletedFalse();


    Optional<Categoria> findByIdAndIsDeletedFalse(Long id);

    boolean existsByNombreIgnoreCase(String nombre);

    Optional<Categoria> findByNombreIgnoreCaseAndIsDeletedFalse(String nombre);
}
