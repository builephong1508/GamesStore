package com.phongle.demo_project.discount.service;

import com.phongle.demo_project.a_common.enums.ErrorCode;
import com.phongle.demo_project.a_common.exception.AppException;
import com.phongle.demo_project.discount.dto.DiscountRequestDto;
import com.phongle.demo_project.discount.dto.DiscountResponseDto;
import com.phongle.demo_project.discount.entity.Discount;
import com.phongle.demo_project.discount.mapper.DiscountMapper;
import com.phongle.demo_project.discount.repository.DiscountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiscountServiceImpl implements DiscountService {

    private final DiscountRepository discountRepository;

    private final DiscountMapper discountMapper;

    public DiscountServiceImpl(DiscountRepository discountRepository, DiscountMapper discountMapper) {
        this.discountRepository = discountRepository;
        this.discountMapper = discountMapper;
    }

    @Override
    public List<DiscountResponseDto> findAll() {
        return discountMapper.toResponseDtoList(discountRepository.findAll());
    }

    @Override
    public DiscountResponseDto findById(int id) {
        return discountMapper.toResponseDto(discountRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.DISCOUNT_NOT_FOUND)));
    }

    private void validateDiscount(Discount discount) {
        if(discount.getCode() == null || discount.getCode().trim().isEmpty()) {
            throw new AppException(ErrorCode.DISCOUNT_CODE_IS_REQUIRED);
        }

        if(discount.getPercent_discount() == null) {
            throw new AppException(ErrorCode.DISCOUNT_PERCENT_DISCOUNT_IS_REQUIRED);
        }

        if(discount.getPercent_discount() < 0 || discount.getPercent_discount() > 100) {
            throw new AppException(ErrorCode.DISCOUNT_PERCENT_DISCOUNT_MUST_BE_BETWEEN_0_AND_100);
        }
    }

    @Override
    public DiscountResponseDto save(DiscountRequestDto discount) {
        Discount discountE = discountMapper.toEntity(discount);
        validateDiscount(discountE);
        return discountMapper.toResponseDto(discountRepository.save(discountE));
    }

    @Override
    public DiscountResponseDto update(int id, DiscountRequestDto discount) {
        Discount existingDiscount = discountRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.DISCOUNT_NOT_FOUND));

        validateDiscount(discountMapper.toEntity(discount));

        existingDiscount.setCode(discount.getCode());
        existingDiscount.setPercent_discount(discount.getPercent_discount());

        return discountMapper.toResponseDto(discountRepository.save(existingDiscount));
    }

    @Override
    public void delete(int id) {
        Discount existingDiscount = discountRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.DISCOUNT_NOT_FOUND));

        discountRepository.delete(existingDiscount);
    }
}
