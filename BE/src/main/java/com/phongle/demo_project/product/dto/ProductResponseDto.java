package com.phongle.demo_project.product.dto;

import com.phongle.demo_project.category.entity.Category;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductResponseDto {
    private Integer id;

    private String name;

    private Double price;

    private String description;

    private String imageUrl;

    private Boolean isActive;

    private List<String> categoryNames;
}
