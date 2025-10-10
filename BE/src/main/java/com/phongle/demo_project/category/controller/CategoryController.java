package com.phongle.demo_project.category.controller;

import com.phongle.demo_project.a_common.response.ApiResponse;
import com.phongle.demo_project.category.dto.CategoryRequestDto;
import com.phongle.demo_project.category.dto.CategoryResponseDto;
import com.phongle.demo_project.category.service.CategoryService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ApiResponse<List<CategoryResponseDto>> findAll() {
        List<CategoryResponseDto> categoryResponseDto = categoryService.findAll();

        return ApiResponse.<List<CategoryResponseDto>>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(categoryResponseDto)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<CategoryResponseDto> findById(@PathVariable int id) {
        CategoryResponseDto categoryResponseDto = categoryService.findById(id);

        return ApiResponse.<CategoryResponseDto>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(categoryResponseDto)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PostMapping
    public ApiResponse<CategoryResponseDto> create(@RequestBody CategoryRequestDto categoryRequestDto) {
        CategoryResponseDto categoryResponseDto = categoryService.save(categoryRequestDto);

        return ApiResponse.<CategoryResponseDto>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(categoryResponseDto)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<CategoryResponseDto> update(@PathVariable int id, @RequestBody CategoryRequestDto categoryRequestDto) {
        CategoryResponseDto categoryResponseDto = categoryService.update(id, categoryRequestDto);

        return ApiResponse.<CategoryResponseDto>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(categoryResponseDto)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> delete(@PathVariable int id) {
        categoryService.delete(id);

        return ApiResponse.builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(null)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
