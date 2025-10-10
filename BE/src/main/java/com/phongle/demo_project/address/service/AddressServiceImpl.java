package com.phongle.demo_project.address.service;

import com.phongle.demo_project.a_common.enums.ErrorCode;
import com.phongle.demo_project.a_common.exception.AppException;
import com.phongle.demo_project.address.dto.AddressDefaultUpdateDto;
import com.phongle.demo_project.address.dto.AddressRequestDto;
import com.phongle.demo_project.address.dto.AddressResponseDto;
import com.phongle.demo_project.address.entity.Address;
import com.phongle.demo_project.address.mapper.AddressMapper;
import com.phongle.demo_project.address.repository.AddressRepository;
import com.phongle.demo_project.user.entity.User;
import com.phongle.demo_project.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;

    private final AddressMapper addressMapper;

    private final UserRepository userRepository;

    public AddressServiceImpl(AddressRepository addressRepository, AddressMapper addressMapper, UserRepository userRepository) {
        this.addressRepository = addressRepository;
        this.addressMapper = addressMapper;
        this.userRepository = userRepository;
    }

    @Override
    public List<AddressResponseDto> getAllAddress() {
        return addressMapper.toAddressResponseDtoList(addressRepository.findAll());
    }

    @Override
    public AddressResponseDto getAddressById(Integer id) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.ADDRESS_NOT_FOUND));

        return addressMapper.toAddressResponseDto(address);
    }

    private void validateAddressForCreate(AddressRequestDto dto) {
        if(dto.getCity() == null || dto.getCity().trim().isEmpty()) {
            throw new AppException(ErrorCode.ADDRESS_CITY_IS_REQUIRED);
        }

        if(dto.getDistrict() == null || dto.getDistrict().trim().isEmpty()) {
            throw new AppException(ErrorCode.ADDRESS_DISTRICT_IS_REQUIRED);
        }

        if(dto.getWard() == null || dto.getWard().trim().isEmpty()) {
            throw new AppException(ErrorCode.ADDRESS_WARD_IS_REQUIRED);
        }

        if(dto.getStreet() == null || dto.getStreet().trim().isEmpty()) {
            throw new AppException(ErrorCode.ADDRESS_STREET_IS_REQUIRED);
        }

        if(dto.getHouseNumber() == null || dto.getHouseNumber().trim().isEmpty()) {
            throw new AppException(ErrorCode.ADDRESS_HOUSE_NUMBER_IS_REQUIRED);
        }
    }

    @Override
    public AddressResponseDto createAddress(AddressRequestDto addressRequestDto, Integer userId) {
        validateAddressForCreate(addressRequestDto);

        User user = new User();

        user.setId(userId);

        Address address = addressMapper.toAddress(addressRequestDto);
        address.setUser(user);

        return addressMapper.toAddressResponseDto(addressRepository.save(address));
    }

    public void validateAddressForUpdate(AddressRequestDto dto) {
        if(dto.getCity() == null || dto.getCity().trim().isEmpty()) {
            throw new AppException(ErrorCode.ADDRESS_CITY_IS_REQUIRED);
        }

        if(dto.getDistrict() == null || dto.getDistrict().trim().isEmpty()) {
            throw new AppException(ErrorCode.ADDRESS_DISTRICT_IS_REQUIRED);
        }

        if(dto.getWard() == null || dto.getWard().trim().isEmpty()) {
            throw new AppException(ErrorCode.ADDRESS_WARD_IS_REQUIRED);
        }

        if(dto.getStreet() == null || dto.getStreet().trim().isEmpty()) {
            throw new AppException(ErrorCode.ADDRESS_STREET_IS_REQUIRED);
        }

        if(dto.getHouseNumber() == null || dto.getHouseNumber().trim().isEmpty()) {
            throw new AppException(ErrorCode.ADDRESS_HOUSE_NUMBER_IS_REQUIRED);
        }
    }

    @Override
    public AddressResponseDto updateAddress(Integer id, AddressRequestDto addressRequestDto) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.ADDRESS_NOT_FOUND));

        validateAddressForUpdate(addressRequestDto);

        User user = userRepository.findById(address.getUser().getId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        addressMapper.updateAddressFromAddressRequestDto(address, addressRequestDto, user);

        return addressMapper.toAddressResponseDto(addressRepository.save(address));


    }

    @Override
    public void deleteAddress(Integer id) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.ADDRESS_NOT_FOUND));

        addressRepository.delete(address);
    }

    @Override
    public AddressResponseDto updateDefaultAddress(Integer id, AddressDefaultUpdateDto addressDefaultUpdateDto) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.ADDRESS_NOT_FOUND));

        address.setIsDefault(addressDefaultUpdateDto.getIsDefault());

        addressRepository.save(address);

        return addressMapper.toAddressResponseDto(address);
    }
}
