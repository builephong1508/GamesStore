package com.phongle.demo_project.product.service;

import com.phongle.demo_project.product.dto.ProductActiveUpdateDto;
import com.phongle.demo_project.product.dto.ProductRequestDto;
import com.phongle.demo_project.product.dto.ProductResponseDto;

import java.util.List;

public interface ProductService {
    List<ProductResponseDto> findAll();
    ProductResponseDto findById(Integer id);
    ProductResponseDto createProduct(ProductRequestDto productRequestDto);
    ProductResponseDto updateProduct(Integer id, ProductRequestDto productRequestDto);
    ProductResponseDto updateActiveStatus(Integer id, ProductActiveUpdateDto productActiveUpdateDto);
    void deleteProduct(Integer id);
}
