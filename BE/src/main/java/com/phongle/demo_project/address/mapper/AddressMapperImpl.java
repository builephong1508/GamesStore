package com.phongle.demo_project.address.mapper;

import com.phongle.demo_project.address.dto.AddressDefaultUpdateDto;
import com.phongle.demo_project.address.dto.AddressRequestDto;
import com.phongle.demo_project.address.dto.AddressResponseDto;
import com.phongle.demo_project.address.entity.Address;
import com.phongle.demo_project.user.entity.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AddressMapperImpl implements AddressMapper {
    @Override
    public AddressResponseDto toAddressResponseDto(Address address) {
        if(address == null) {
            return null;
        }

        AddressResponseDto addressResponseDto = new AddressResponseDto();
        addressResponseDto.setId(address.getId());
        addressResponseDto.setCity(address.getCity());
        addressResponseDto.setDistrict(address.getDistrict());
        addressResponseDto.setStreet(address.getStreet());
        addressResponseDto.setWard(address.getWard());
        addressResponseDto.setHouseNumber(address.getHouseNumber());
        addressResponseDto.setUserId(address.getUser().getId());
        addressResponseDto.setDefaultAddress(address.getIsDefault());

        return addressResponseDto;
    }

    @Override
    public List<AddressResponseDto> toAddressResponseDtoList(List<Address> addresses) {
        if(addresses == null) {
            return List.of();
        }

        List<AddressResponseDto> addressResponseDtoList = new ArrayList<>();
        for(Address address : addresses) {
            addressResponseDtoList.add(toAddressResponseDto(address));
        }
        return addressResponseDtoList;
    }

    @Override
    public Address toAddress(AddressRequestDto addressRequestDto) {
        if(addressRequestDto == null) {
            return null;
        }

        Address address = new Address();
        address.setCity(addressRequestDto.getCity());
        address.setDistrict(addressRequestDto.getDistrict());
        address.setStreet(addressRequestDto.getStreet());
        address.setWard(addressRequestDto.getWard());
        address.setHouseNumber(addressRequestDto.getHouseNumber());

        return address;
    }

    @Override
    public void updateAddressFromAddressRequestDto(Address address, AddressRequestDto addressRequestDto, User user) {
        if(addressRequestDto == null || address == null) {
            return;
        }

        address.setCity(addressRequestDto.getCity());
        address.setDistrict(addressRequestDto.getDistrict());
        address.setStreet(addressRequestDto.getStreet());
        address.setWard(addressRequestDto.getWard());
        address.setHouseNumber(addressRequestDto.getHouseNumber());
        address.setUser(user);
    }

    @Override
    public void updateDefaultAddressFromAddressDefaultUpdateDto(Address address, AddressDefaultUpdateDto dto) {
        address.setIsDefault(dto.getIsDefault());
    }
}
