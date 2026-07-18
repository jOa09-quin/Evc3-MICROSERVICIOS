package com.microservicios.product_service.mapper;

import com.microservicios.product_service.dto.ProductDTO;
import com.microservicios.product_service.dto.ProductRequestDTO;
import com.microservicios.product_service.entity.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDTO toDTO(Product product);

    Product toEntity(ProductRequestDTO dto);

    List<ProductDTO> toDTOList(List<Product> products);
}