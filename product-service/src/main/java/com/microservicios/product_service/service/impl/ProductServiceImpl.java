package com.microservicios.product_service.service.impl;

import com.microservicios.product_service.dto.ProductDTO;
import com.microservicios.product_service.dto.ProductRequestDTO;
import com.microservicios.product_service.entity.Product;
import com.microservicios.product_service.mapper.ProductMapper;
import com.microservicios.product_service.repository.ProductRepository;
import com.microservicios.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductDTO> findAll() {
        return productMapper.toDTOList(productRepository.findAll());
    }

    @Override
    public ProductDTO findById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));
        return productMapper.toDTO(product);
    }

    @Override
    public ProductDTO save(ProductRequestDTO dto) {
        Product product = productMapper.toEntity(dto);
        return productMapper.toDTO(productRepository.save(product));
    }

    @Override
    public ProductDTO update(Long id, ProductRequestDTO dto) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setPrice(dto.getPrice());
        existing.setStock(dto.getStock());
        return productMapper.toDTO(productRepository.save(existing));
    }

    @Override
    public void delete(Long id) {
        productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));
        productRepository.deleteById(id);
    }
}
