package com.phongle.demo_project.address.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddressResponseDto {
    private Integer id;
    private String city;
    private String district;
    private String ward;
    private String street;
    private String houseNumber;
    private Integer userId;
    private Boolean defaultAddress;
}
