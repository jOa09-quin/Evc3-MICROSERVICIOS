package com.microservicios.product_service.service;

import com.microservicios.product_service.dto.ProductDTO;
import com.microservicios.product_service.dto.ProductRequestDTO;

import java.util.List;

public interface ProductService {
    List<ProductDTO> findAll();
    ProductDTO findById(Long id);
    ProductDTO save(ProductRequestDTO dto);
    ProductDTO update(Long id, ProductRequestDTO dto);
    void delete(Long id);
}