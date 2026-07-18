package com.microservicios.order_service.controller;

import com.microservicios.order_service.dto.OrderDTO;
import com.microservicios.order_service.dto.OrderRequestDTO;
import com.microservicios.order_service.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Tag(name = "Order Service", description = "CRUD de órdenes - se comunica con product-service")
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    @Operation(summary = "Listar todas las órdenes")
    public ResponseEntity<List<OrderDTO>> findAll() {
        return ResponseEntity.ok(orderService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener orden por ID")
    public ResponseEntity<OrderDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Crear nueva orden (valida producto en product-service)")
    public ResponseEntity<OrderDTO> save(@RequestBody OrderRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.save(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar orden")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        orderService.delete(id);
        return ResponseEntity.noContent().build();
    }
}