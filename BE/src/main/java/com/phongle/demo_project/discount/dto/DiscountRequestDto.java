package com.phongle.demo_project.discount.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DiscountRequestDto {
    private String code;
    private Double percent_discount;
}
