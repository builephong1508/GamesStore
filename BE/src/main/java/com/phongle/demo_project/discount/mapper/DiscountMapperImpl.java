package com.phongle.demo_project.discount.mapper;

import com.phongle.demo_project.discount.dto.DiscountRequestDto;
import com.phongle.demo_project.discount.dto.DiscountResponseDto;
import com.phongle.demo_project.discount.entity.Discount;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class DiscountMapperImpl implements DiscountMapper {
    @Override
    public Discount toEntity(DiscountRequestDto discountRequestDto) {
        if(discountRequestDto == null) {
            return null;
        }

        Discount discount = new Discount();
        discount.setCode(discountRequestDto.getCode());
        discount.setPercent_discount(discountRequestDto.getPercent_discount());

        return discount;
    }

    @Override
    public DiscountResponseDto toResponseDto(Discount discount) {
        if(discount == null) {
            return null;
        }

        DiscountResponseDto discountResponseDto = new DiscountResponseDto();
        discountResponseDto.setId(discount.getId());
        discountResponseDto.setCode(discount.getCode());
        discountResponseDto.setPercent_discount(discount.getPercent_discount());

        return discountResponseDto;
    }

    @Override
    public List<DiscountResponseDto> toResponseDtoList(List<Discount> discounts) {
        if (discounts == null || discounts.isEmpty()) {
            return List.of();
        }

        return discounts.stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }
}
