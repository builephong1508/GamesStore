package com.phongle.demo_project.category.mapper;

import com.phongle.demo_project.category.dto.CategoryRequestDto;
import com.phongle.demo_project.category.dto.CategoryResponseDto;
import com.phongle.demo_project.category.entity.Category;

import java.util.List;

public interface CategoryMapper {
    Category toEntity(CategoryRequestDto categoryRequestDto);
    CategoryResponseDto toResponseDto(Category category);
    List<CategoryResponseDto> toResponseDtoList(List<Category> categories);
}
