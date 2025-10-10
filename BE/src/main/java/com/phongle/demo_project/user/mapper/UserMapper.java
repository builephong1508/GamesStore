package com.phongle.demo_project.user.mapper;

import com.phongle.demo_project.user.dto.UserCreateDto;
import com.phongle.demo_project.user.dto.UserRequestDto;
import com.phongle.demo_project.user.dto.UserResponseDto;
import com.phongle.demo_project.user.dto.UserUpdateDto;
import com.phongle.demo_project.user.entity.User;

import java.util.List;

public interface UserMapper {
    User fromUserCreateDto(UserCreateDto userCreateDto);
    User fromUserUpdateDto(UserUpdateDto userUpdateDto);
    User fromUserRequestDto(UserRequestDto userRequestDto);
    UserResponseDto toUserResponseDto(User user);
    List<UserResponseDto> toUserResponseDtoList(List<User> users);
}
