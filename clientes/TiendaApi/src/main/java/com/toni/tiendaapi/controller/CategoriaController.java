package com.toni.tiendaapi.controller;

import com.toni.tiendaapi.dto.CategoriaRequestDto;
import com.toni.tiendaapi.dto.CategoriaResponseDto;
import com.toni.tiendaapi.mapper.CategoriaMapper;
import com.toni.tiendaapi.model.Categoria;
import com.toni.tiendaapi.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/categorias")
@RestController
public class CategoriaController {
    private final CategoriaService categoriaService;
    private final CategoriaMapper categoriaMapper;

    public CategoriaController(CategoriaService categoriaService, CategoriaMapper categoriaMapper) {
        this.categoriaService = categoriaService;
        this.categoriaMapper = categoriaMapper;
    }

    @GetMapping
    public ResponseEntity<List<CategoriaResponseDto>> getAllCategorias() {

        return ResponseEntity.ok(categoriaMapper.toResponse(categoriaService.findAll()));

    }


    @GetMapping("/{id}")
    public ResponseEntity<CategoriaResponseDto> getCategoriaPorId(@PathVariable long id) {
        Categoria categoria = categoriaService.findById(id);
        return ResponseEntity.ok(categoriaMapper.toResponse(categoria));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaResponseDto> updateCategoria(@PathVariable long id, @Valid @RequestBody CategoriaRequestDto dto) {
        Categoria categoriaGuardada = categoriaService.update(id, categoriaMapper.toModel(dto));
        return ResponseEntity.ok(categoriaMapper.toResponse(categoriaGuardada));


    }

    @PostMapping
    public ResponseEntity<CategoriaResponseDto> saveCategoria(@Valid @RequestBody CategoriaRequestDto dto) {
        Categoria categoriaGuardada = categoriaService.save(categoriaMapper.toModel(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaMapper.toResponse(categoriaGuardada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategoria(@PathVariable long id) {
        categoriaService.deleteById(id);
        return ResponseEntity.ok("Categoria eliminada correctamente");
    }
}
