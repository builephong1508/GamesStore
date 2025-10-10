package com.phongle.demo_project.user.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserResponseDto {
    private Integer id;
    private String username;
    private String email;
    private String phone_number;
    private List<String> roleNames;
}
