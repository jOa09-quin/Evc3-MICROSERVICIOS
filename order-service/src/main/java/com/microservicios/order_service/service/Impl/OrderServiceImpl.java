package com.microservicios.order_service.service.impl;

import com.microservicios.order_service.client.ProductClient;
import com.microservicios.order_service.dto.OrderDTO;
import com.microservicios.order_service.dto.OrderRequestDTO;
import com.microservicios.order_service.dto.ProductResponseDTO;
import com.microservicios.order_service.entity.Order;
import com.microservicios.order_service.mapper.OrderMapper;
import com.microservicios.order_service.repository.OrderRepository;
import com.microservicios.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final ProductClient productClient;

    @Override
    public List<OrderDTO> findAll() {
        return orderMapper.toDTOList(orderRepository.findAll());
    }

    @Override
    public OrderDTO findById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada con id: " + id));
        return orderMapper.toDTO(order);
    }

    @Override
    public OrderDTO save(OrderRequestDTO dto) {
        ProductResponseDTO product = productClient.getProductById(dto.getProductId());

        if (product == null) {
            throw new RuntimeException("Producto no encontrado con id: " + dto.getProductId());
        }

        if (product.getStock() < dto.getQuantity()) {
            throw new RuntimeException("Stock insuficiente. Stock disponible: " + product.getStock());
        }

        Order order = Order.builder()
                .productId(dto.getProductId())
                .quantity(dto.getQuantity())
                .totalPrice(product.getPrice() * dto.getQuantity())
                .build();

        return orderMapper.toDTO(orderRepository.save(order));
    }

    @Override
    public void delete(Long id) {
        orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada con id: " + id));
        orderRepository.deleteById(id);
    }
}