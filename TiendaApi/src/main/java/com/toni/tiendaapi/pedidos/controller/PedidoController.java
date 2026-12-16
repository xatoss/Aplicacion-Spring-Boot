package com.toni.tiendaapi.pedidos.controller;


import com.toni.tiendaapi.dto.PageResponseDto;
import com.toni.tiendaapi.pedidos.dto.PedidoRequestDto;
import com.toni.tiendaapi.pedidos.dto.PedidoResponseDto;
import com.toni.tiendaapi.pedidos.mapper.PedidoMapper;
import com.toni.tiendaapi.pedidos.model.Pedido;
import com.toni.tiendaapi.pedidos.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoMapper pedidoMapper;
    private final PedidoService pedidoService;

    public PedidoController(PedidoMapper pedidoMapper, PedidoService pedidoService) {
        this.pedidoMapper = pedidoMapper;
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public ResponseEntity<PageResponseDto<PedidoResponseDto>> getAllPedidos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction
    ) {
        Sort sort = direction.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Pedido> pagePedido = pedidoService.findAll(pageable);
        Page<PedidoResponseDto> pageDto = pagePedido.map(pedidoMapper::toResponse);
        return ResponseEntity.ok(PageResponseDto.of(pageDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDto> getPedidoById(@PathVariable String id) {
        Pedido pedido = pedidoService.findById(id);
        return ResponseEntity.ok(pedidoMapper.toResponse(pedido));
    }

    @PostMapping
    public ResponseEntity<PedidoResponseDto> savePedido(@Valid @RequestBody PedidoRequestDto dto) {
        Pedido pedidoGuardado = pedidoService.save(pedidoMapper.toModel(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoMapper.toResponse(pedidoGuardado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PedidoResponseDto> updatePedido(@PathVariable String id, @Valid @RequestBody PedidoRequestDto dto) {
        Pedido pedidoGuardado = pedidoService.update(id, pedidoMapper.toModel(dto));
        return ResponseEntity.ok(pedidoMapper.toResponse(pedidoGuardado));


    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePedido(@PathVariable String id) {
        pedidoService.deleteById(id);
        return ResponseEntity.ok("Pedido eliminado correctamente");
    }
}
