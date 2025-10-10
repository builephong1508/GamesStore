package com.phongle.demo_project.discount.controller;

import com.phongle.demo_project.a_common.response.ApiResponse;
import com.phongle.demo_project.discount.dto.DiscountRequestDto;
import com.phongle.demo_project.discount.dto.DiscountResponseDto;
import com.phongle.demo_project.discount.service.DiscountService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/discounts")
public class DiscountController {

    private final DiscountService discountService;

    public DiscountController(DiscountService discountService) {
        this.discountService = discountService;
    }

    @GetMapping
    public ApiResponse<List<DiscountResponseDto>> findAllDiscounts() {
        List<DiscountResponseDto> discountResponseDto = discountService.findAll();

        return ApiResponse.<List<DiscountResponseDto>>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(discountResponseDto)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<DiscountResponseDto> findDiscountById(@PathVariable int id) {
        DiscountResponseDto discount = discountService.findById(id);

        return ApiResponse.<DiscountResponseDto>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(discount)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PostMapping
    public ApiResponse<?> createDiscount(@RequestBody DiscountRequestDto discountRequestDto) {
        DiscountResponseDto discount = discountService.save(discountRequestDto);

        return ApiResponse.builder()
                .status(200)
                .success(true)
                .message("Create discount successfully")
                .data(discount)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<?> updateDiscount(@PathVariable int id, @RequestBody DiscountRequestDto discountRequestDto) {
        DiscountResponseDto discount = discountService.update(id, discountRequestDto);

        return ApiResponse.builder()
                .status(200)
                .success(true)
                .message("Update discount successfully")
                .data(discount)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> deleteDiscount(@PathVariable int id) {
        discountService.delete(id);

        return ApiResponse.builder()
                .status(200)
                .success(true)
                .message("Delete discount successfully")
                .data(null)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
