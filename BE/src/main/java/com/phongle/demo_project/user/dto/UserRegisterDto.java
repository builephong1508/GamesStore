package com.phongle.demo_project.user.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRegisterDto {
    private String username;
    private String password;
    private String email;
    private String phoneNumber;
}
