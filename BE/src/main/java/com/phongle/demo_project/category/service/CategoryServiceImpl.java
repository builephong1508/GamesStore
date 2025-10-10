package com.phongle.demo_project.category.service;

import com.phongle.demo_project.a_common.enums.ErrorCode;
import com.phongle.demo_project.a_common.exception.AppException;
import com.phongle.demo_project.category.dto.CategoryRequestDto;
import com.phongle.demo_project.category.dto.CategoryResponseDto;
import com.phongle.demo_project.category.entity.Category;
import com.phongle.demo_project.category.mapper.CategoryMapper;
import com.phongle.demo_project.category.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    private final CategoryMapper categoryMapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    @Override
    public List<CategoryResponseDto> findAll() {
        return categoryMapper.toResponseDtoList(categoryRepository.findAll());
    }

    @Override
    public CategoryResponseDto findById(int id) {
        return categoryMapper.toResponseDto(categoryRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND)));
    }

    private void validateCategory(Category category) {
        if(category.getName() == null || category.getName().trim().isEmpty()) {
            throw new AppException(ErrorCode.CATEGORY_NAME_IS_REQUIRED);
        }
    }

    @Override
    public CategoryResponseDto save(CategoryRequestDto categoryRequestDto) {
        Category category = categoryMapper.toEntity(categoryRequestDto);
        validateCategory(category);

        return categoryMapper.toResponseDto(categoryRepository.save(category));
    }

    @Override
    public CategoryResponseDto update(int id, CategoryRequestDto categoryRequestDto) {
        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));

        validateCategory(categoryMapper.toEntity(categoryRequestDto));
        existingCategory.setName(categoryRequestDto.getName());

        return categoryMapper.toResponseDto(categoryRepository.save(existingCategory));
    }

    @Override
    public void delete(int id) {
        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));

        categoryRepository.delete(existingCategory);
    }
}
