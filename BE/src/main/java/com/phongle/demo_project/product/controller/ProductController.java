package com.phongle.demo_project.product.controller;

import com.phongle.demo_project.a_common.response.ApiResponse;
import com.phongle.demo_project.product.dto.ProductActiveUpdateDto;
import com.phongle.demo_project.product.dto.ProductRequestDto;
import com.phongle.demo_project.product.dto.ProductResponseDto;
import com.phongle.demo_project.product.service.ProductService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RequestMapping("/products")
@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ApiResponse<List<ProductResponseDto>> findAll() {
        List<ProductResponseDto> productResponseDtoList = productService.findAll();

        return ApiResponse.<List<ProductResponseDto>>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(productResponseDtoList)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<ProductResponseDto> findById(@PathVariable int id) {
        ProductResponseDto productResponseDto = productService.findById(id);

        return ApiResponse.<ProductResponseDto>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(productResponseDto)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PostMapping
    public ApiResponse<ProductResponseDto> createProduct(@RequestBody ProductRequestDto productRequestDto) {
        ProductResponseDto productResponseDto = productService.createProduct(productRequestDto);

        return ApiResponse.<ProductResponseDto>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(productResponseDto)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<ProductResponseDto> updateProduct(@PathVariable int id, @RequestBody ProductRequestDto productRequestDto) {
        ProductResponseDto productResponseDto = productService.updateProduct(id, productRequestDto);

        return ApiResponse.<ProductResponseDto>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(productResponseDto)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> deleteProduct(@PathVariable int id) {
        productService.deleteProduct(id);

        return ApiResponse.builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(null)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PatchMapping({"/{id}"})
    public ApiResponse<?> updateStatusProduct(@PathVariable int id, @RequestBody ProductActiveUpdateDto productActiveUpdateDto) {
        productService.updateActiveStatus(id, productActiveUpdateDto);

        return ApiResponse.builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(null)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
