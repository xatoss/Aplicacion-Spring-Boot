package com.toni.tiendaapi.service;

import com.toni.tiendaapi.exceptions.CategoriaConflictException;
import com.toni.tiendaapi.exceptions.CategoriaNotFoundException;
import com.toni.tiendaapi.model.Categoria;
import com.toni.tiendaapi.repository.CategoriaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {

        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public Page<Categoria> findAll(Pageable pageable) {
        return categoriaRepository.findByIsDeletedFalse(pageable);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        findById(id);
        categoriaRepository.softDeleteById(id);
    }

    @Override
    public Categoria save(Categoria categoria) {
        if (categoriaRepository.existsByNombreIgnoreCase(categoria.getNombre())) {
            throw new CategoriaConflictException(categoria.getNombre());
        }

        return categoriaRepository.save(categoria);

    }

    @Override
    public Categoria findById(Long id) {


        return categoriaRepository.findByIdAndIsDeletedFalse(id).orElseThrow(() -> new CategoriaNotFoundException(id));
    }

    @Override
    public Categoria update(Long id, Categoria categoria) {
        Categoria categoriaExiste = findById(id);
        if (!categoriaExiste.getNombre().equalsIgnoreCase(categoria.getNombre()) && categoriaRepository.existsByNombreIgnoreCase(categoria.getNombre())) {
            throw new CategoriaConflictException(categoria.getNombre());
        }

        categoriaExiste.setNombre(categoria.getNombre());
        return categoriaRepository.save(categoriaExiste);

    }

    @Override
    public Categoria findByNombre(String nombre) {
        return categoriaRepository.findByNombreIgnoreCaseAndIsDeletedFalse(nombre).orElseThrow(() -> new CategoriaNotFoundException(nombre));
    }
}
