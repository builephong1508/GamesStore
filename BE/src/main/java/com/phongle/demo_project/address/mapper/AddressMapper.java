package com.phongle.demo_project.address.mapper;

import com.phongle.demo_project.address.dto.AddressDefaultUpdateDto;
import com.phongle.demo_project.address.dto.AddressRequestDto;
import com.phongle.demo_project.address.dto.AddressResponseDto;
import com.phongle.demo_project.address.entity.Address;
import com.phongle.demo_project.user.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;

@Component()
public interface AddressMapper {
    AddressResponseDto toAddressResponseDto(Address address);
    List<AddressResponseDto> toAddressResponseDtoList(List<Address> addresses);
    Address toAddress(AddressRequestDto addressRequestDto);
    void updateAddressFromAddressRequestDto(Address address, AddressRequestDto addressRequestDto, User user);
    void updateDefaultAddressFromAddressDefaultUpdateDto(Address address, AddressDefaultUpdateDto addressDefaultUpdateDto);
}
