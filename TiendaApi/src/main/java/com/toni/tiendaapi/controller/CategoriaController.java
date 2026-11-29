package com.toni.tiendaapi.controller;

import com.toni.tiendaapi.dto.CategoriaRequestDto;
import com.toni.tiendaapi.dto.CategoriaResponseDto;
import com.toni.tiendaapi.dto.PageResponseDto;
import com.toni.tiendaapi.mapper.CategoriaMapper;
import com.toni.tiendaapi.model.Categoria;
import com.toni.tiendaapi.service.CategoriaService;
import com.toni.tiendaapi.utils.PaginationLinksUtils;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Optional;

@RequestMapping("/categorias")
@RestController
public class CategoriaController {
    private final CategoriaService categoriaService;
    private final CategoriaMapper categoriaMapper;

    private final PaginationLinksUtils paginationLinksUtils;

    public CategoriaController(CategoriaService categoriaService, CategoriaMapper categoriaMapper, PaginationLinksUtils paginationLinksUtils) {
        this.categoriaService = categoriaService;
        this.categoriaMapper = categoriaMapper;
        this.paginationLinksUtils = paginationLinksUtils;
    }

    @GetMapping
    public ResponseEntity<PageResponseDto<CategoriaResponseDto>> getAllCategorias(
            @RequestParam Optional<String> nombre,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction


    ) {

        Sort sort = direction.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Categoria> pageCategoria = categoriaService.findAll(nombre, pageable);
        Page<CategoriaResponseDto> pageDto = pageCategoria.map(categoriaMapper::toResponse);
        UriComponentsBuilder uriBuilder = ServletUriComponentsBuilder.fromCurrentRequest();
        String linkHeader = paginationLinksUtils.createLinkHeader(pageDto, uriBuilder);
        ResponseEntity.BodyBuilder response = ResponseEntity.ok();

        if (!linkHeader.isEmpty()) {
            response.header(HttpHeaders.LINK, linkHeader);

        }
        return response.body(PageResponseDto.of(pageDto));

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
