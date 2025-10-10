package com.phongle.demo_project.category.mapper;

import com.phongle.demo_project.category.dto.CategoryRequestDto;
import com.phongle.demo_project.category.dto.CategoryResponseDto;
import com.phongle.demo_project.category.entity.Category;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CategoryMapperImpl implements CategoryMapper {

    @Override
    public Category toEntity(CategoryRequestDto categoryRequestDto) {
        if(categoryRequestDto == null) {
            return null;
        }

        Category category = new Category();
        category.setName(categoryRequestDto.getName());

        return category;
    }

    @Override
    public CategoryResponseDto toResponseDto(Category category) {
        if(category == null) {
            return null;
        }

        CategoryResponseDto categoryResponseDto = new CategoryResponseDto();
        categoryResponseDto.setId(category.getId());
        categoryResponseDto.setName(category.getName());

        return categoryResponseDto;
    }

    @Override
    public List<CategoryResponseDto> toResponseDtoList(List<Category> categories) {
        if(categories == null || categories.isEmpty()) {
            return List.of();
        }

        return categories.stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }
}
