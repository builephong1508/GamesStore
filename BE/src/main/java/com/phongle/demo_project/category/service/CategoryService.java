package com.phongle.demo_project.category.service;

import com.phongle.demo_project.category.dto.CategoryRequestDto;
import com.phongle.demo_project.category.dto.CategoryResponseDto;

import java.util.List;

public interface CategoryService {
    List<CategoryResponseDto> findAll();
    CategoryResponseDto findById(int id);
    CategoryResponseDto save(CategoryRequestDto categoryRequestDto);
    CategoryResponseDto update(int id, CategoryRequestDto categoryRequestDto);
    void delete(int id);
}
