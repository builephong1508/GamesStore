package com.phongle.demo_project.discount.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DiscountResponseDto {
    private int id;
    private String code;
    private Double percent_discount;
}
