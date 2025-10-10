package com.phongle.demo_project.discount.service;

import com.phongle.demo_project.discount.dto.DiscountRequestDto;
import com.phongle.demo_project.discount.dto.DiscountResponseDto;

import java.util.List;

public interface DiscountService {
    List<DiscountResponseDto> findAll();
    DiscountResponseDto findById(int id);
    DiscountResponseDto save(DiscountRequestDto discount);
    DiscountResponseDto update(int id, DiscountRequestDto discount);
    void delete(int id);
}
