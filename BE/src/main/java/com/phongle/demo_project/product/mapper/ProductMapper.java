package com.phongle.demo_project.product.mapper;

import com.phongle.demo_project.category.entity.Category;
import com.phongle.demo_project.product.dto.ProductActiveUpdateDto;
import com.phongle.demo_project.product.dto.ProductRequestDto;
import com.phongle.demo_project.product.dto.ProductResponseDto;
import com.phongle.demo_project.product.entity.Product;

import java.util.List;

public interface ProductMapper {
    // Chuyển từ Entity sang DTO
    ProductResponseDto toProductResponseDto(Product product);
    List<ProductResponseDto> toProductResponseDtoList(List<Product> products);

    // Chuyển từ request sang entity
    Product toProduct(ProductRequestDto productRequestDto, List<Category> categories);

    void updateProductFromDto(Product product, ProductRequestDto productRequestDto, List<Category> categories);

    void updateActiveStatus(Product product, ProductActiveUpdateDto dto);
}
