package com.phongle.demo_project.address.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddressRequestDto {
    private String city;

    private String district;

    private String ward;

    private String street;

    private String houseNumber;

    private Integer userId;
}
