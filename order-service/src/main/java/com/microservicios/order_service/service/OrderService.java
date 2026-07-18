package com.microservicios.order_service.service;

import com.microservicios.order_service.dto.OrderDTO;
import com.microservicios.order_service.dto.OrderRequestDTO;

import java.util.List;

public interface OrderService {
    List<OrderDTO> findAll();
    OrderDTO findById(Long id);
    OrderDTO save(OrderRequestDTO dto);
    void delete(Long id);
}