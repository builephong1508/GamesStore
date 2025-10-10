package com.phongle.demo_project.address.controller;

import com.phongle.demo_project.a_common.response.ApiResponse;
import com.phongle.demo_project.address.dto.AddressDefaultUpdateDto;
import com.phongle.demo_project.address.dto.AddressRequestDto;
import com.phongle.demo_project.address.dto.AddressResponseDto;
import com.phongle.demo_project.address.mapper.AddressMapper;
import com.phongle.demo_project.address.service.AddressService;
import com.phongle.demo_project.user.entity.User;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/addresses")
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @GetMapping
    public ApiResponse<List<AddressResponseDto>> getAllAddress() {
        List<AddressResponseDto> addressResponseDtoList = addressService.getAllAddress();

        return ApiResponse.<List<AddressResponseDto>>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(addressResponseDtoList)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<AddressResponseDto> getAddressById(@PathVariable int id) {
        AddressResponseDto addressResponseDto = addressService.getAddressById(id);

        return ApiResponse.<AddressResponseDto>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(addressResponseDto)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PostMapping("/{userId}")
    public ApiResponse<AddressResponseDto> createAddress(@RequestBody AddressRequestDto addressRequestDto, @PathVariable Integer userId) {
        AddressResponseDto addressResponseDto = addressService.createAddress(addressRequestDto, userId);

        return ApiResponse.<AddressResponseDto>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(addressResponseDto)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<AddressResponseDto> updateAddress(@PathVariable Integer id, @RequestBody AddressRequestDto addressRequestDto) {
        AddressResponseDto addressResponseDto = addressService.updateAddress(id, addressRequestDto);

        return ApiResponse.<AddressResponseDto>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(addressResponseDto)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PatchMapping("/{id}")
    public ApiResponse<AddressResponseDto> updateDefaultAddress(@PathVariable Integer id, @RequestBody AddressDefaultUpdateDto addressDefaultUpdateDto) {
        AddressResponseDto addressResponseDto = addressService.updateDefaultAddress(id, addressDefaultUpdateDto);

        return ApiResponse.<AddressResponseDto>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(addressResponseDto)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> deleteAddress(@PathVariable Integer id) {
        addressService.deleteAddress(id);

        return ApiResponse.builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(null)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
