package com.phongle.demo_project.product.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductRequestDto {
    private String name;

    private Double price;

    private String description;

    private String imageUrl;

    private List<Integer> categoryIds;
}
