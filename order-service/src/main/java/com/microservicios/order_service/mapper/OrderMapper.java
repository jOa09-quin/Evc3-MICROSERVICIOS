package com.microservicios.order_service.mapper;

import com.microservicios.order_service.dto.OrderDTO;
import com.microservicios.order_service.dto.OrderRequestDTO;
import com.microservicios.order_service.entity.Order;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderDTO toDTO(Order order);

    Order toEntity(OrderRequestDTO dto);

    List<OrderDTO> toDTOList(List<Order> orders);
}