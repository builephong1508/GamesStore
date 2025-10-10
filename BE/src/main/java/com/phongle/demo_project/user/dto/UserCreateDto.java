package com.phongle.demo_project.user.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserCreateDto {
    private String username;
    private String password;
    private String email;
    private String phone_number;
    private List<Integer> roleIds;
}
