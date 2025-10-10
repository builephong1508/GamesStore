package com.phongle.demo_project.user.mapper;

import com.phongle.demo_project.user.dto.UserCreateDto;
import com.phongle.demo_project.user.dto.UserRequestDto;
import com.phongle.demo_project.user.dto.UserResponseDto;
import com.phongle.demo_project.user.dto.UserUpdateDto;
import com.phongle.demo_project.user.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User fromUserCreateDto(UserCreateDto userCreateDto) {
        if (userCreateDto == null) {
            return null;
        }

        User user = new User();
        user.setUsername(userCreateDto.getUsername());
        user.setPassword(userCreateDto.getPassword());
        user.setEmail(userCreateDto.getEmail());
        user.setPhone_number(userCreateDto.getPhone_number());

        return user;
    }

    @Override
    public User fromUserUpdateDto(UserUpdateDto userUpdateDto) {
        if (userUpdateDto == null) {
            return null;
        }

        User user = new User();
        user.setPassword(userUpdateDto.getPassword());
        user.setEmail(userUpdateDto.getEmail());
        user.setPhone_number(userUpdateDto.getPhone_number());

        return user;
    }

    @Override
    public User fromUserRequestDto(UserRequestDto userRequestDto) {
        if (userRequestDto == null) {
            return null;
        }

        User user = new User();
        user.setUsername(userRequestDto.getUsername());
        user.setPassword(userRequestDto.getPassword());
        user.setEmail(userRequestDto.getEmail());
        user.setPhone_number(userRequestDto.getPhone_number());

        return user;
    }

    @Override
    public UserResponseDto toUserResponseDto(User user) {
        if (user == null) {
            return null;
        }

        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setId(user.getId());
        responseDto.setUsername(user.getUsername());
        responseDto.setEmail(user.getEmail());
        responseDto.setPhone_number(user.getPhone_number());

        if (user.getRoles() != null && !user.getRoles().isEmpty()) {
            List<String> roleNames = user.getRoles().stream()
                    .map(role -> role.getName().getName()) // Lấy display name từ enum
                    .collect(Collectors.toList());
            responseDto.setRoleNames(roleNames);
        }
        // Không map password vào response vì lý do bảo mật

        return responseDto;
    }

    @Override
    public List<UserResponseDto> toUserResponseDtoList(List<User> users) {
        if (users == null || users.isEmpty()) {
            return List.of();
        }

        return users.stream()
                .map(this::toUserResponseDto)
                .collect(Collectors.toList());
    }
}