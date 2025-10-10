package com.phongle.demo_project.discount.mapper;

import com.phongle.demo_project.discount.dto.DiscountRequestDto;
import com.phongle.demo_project.discount.dto.DiscountResponseDto;
import com.phongle.demo_project.discount.entity.Discount;

import java.util.List;

public interface DiscountMapper {
    Discount toEntity(DiscountRequestDto discountRequestDto);
    DiscountResponseDto toResponseDto(Discount discount);
    List<DiscountResponseDto> toResponseDtoList(List<Discount> discounts);
}
