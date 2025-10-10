package com.phongle.demo_project.product.mapper;

import com.phongle.demo_project.category.entity.Category;
import com.phongle.demo_project.product.dto.ProductActiveUpdateDto;
import com.phongle.demo_project.product.dto.ProductRequestDto;
import com.phongle.demo_project.product.dto.ProductResponseDto;
import com.phongle.demo_project.product.entity.Product;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public ProductResponseDto toProductResponseDto(Product product) {
        if(product == null) {
            return null;
        }

        ProductResponseDto productResponseDto = new ProductResponseDto();
        productResponseDto.setId(product.getId());
        productResponseDto.setName(product.getName());
        productResponseDto.setPrice(product.getPrice());
        productResponseDto.setDescription(product.getDescription());
        productResponseDto.setIsActive(product.getIsActive());

        productResponseDto.setCategoryNames(
                product.getCategories().stream()
                        .map(Category::getName)
                        .toList()
        );

        productResponseDto.setImageUrl(product.getImageUrl());

        return productResponseDto;
    }

    @Override
    public List<ProductResponseDto> toProductResponseDtoList(List<Product> products) {
        if(products == null || products.isEmpty()) {
            return List.of();
        }

        List<ProductResponseDto> productResponseDtoList = new ArrayList<>();
        for(Product product : products) {
            productResponseDtoList.add(toProductResponseDto(product));
        }
        return productResponseDtoList;
    }

    @Override
    public Product toProduct(ProductRequestDto productRequestDto, List<Category> categories) {
        if(productRequestDto == null) {
            return null;
        }

        Product product = new Product();
        product.setName(productRequestDto.getName());
        product.setPrice(productRequestDto.getPrice());
        product.setDescription(productRequestDto.getDescription());
        product.setCategories(categories);
        product.setImageUrl(productRequestDto.getImageUrl());

        return product;
    }

    @Override
    public void updateProductFromDto(Product product, ProductRequestDto productRequestDto, List<Category> categories) {
        if(product == null || productRequestDto == null) {
            return;
        }

        product.setName(productRequestDto.getName());
        product.setPrice(productRequestDto.getPrice());
        product.setDescription(productRequestDto.getDescription());
        product.setCategories(categories);
        product.setImageUrl(productRequestDto.getImageUrl());

    }

    @Override
    public void updateActiveStatus(Product product, ProductActiveUpdateDto dto) {
        product.setIsActive(dto.getIsActive());
    }
}
