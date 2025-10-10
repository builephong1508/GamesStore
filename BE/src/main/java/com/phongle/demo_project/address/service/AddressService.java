package com.phongle.demo_project.address.service;

import com.phongle.demo_project.address.dto.AddressDefaultUpdateDto;
import com.phongle.demo_project.address.dto.AddressRequestDto;
import com.phongle.demo_project.address.dto.AddressResponseDto;

import java.util.List;

public interface AddressService {
    List<AddressResponseDto> getAllAddress();
    AddressResponseDto getAddressById(Integer id);
    AddressResponseDto createAddress(AddressRequestDto addressRequestDto, Integer userId);
    AddressResponseDto updateAddress(Integer id, AddressRequestDto addressRequestDto);
    void deleteAddress(Integer id);
    AddressResponseDto updateDefaultAddress(Integer id, AddressDefaultUpdateDto addressDefaultUpdateDto);
}
