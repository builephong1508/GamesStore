package com.phongle.demo_project.user.controller;

import com.phongle.demo_project.a_common.response.ApiResponse;
import com.phongle.demo_project.user.dto.RoleUpdateDto;
import com.phongle.demo_project.user.dto.UserCreateDto;
import com.phongle.demo_project.user.dto.UserRegisterDto;
import com.phongle.demo_project.user.dto.UserResponseDto;
import com.phongle.demo_project.user.dto.UserUpdateDto;
import com.phongle.demo_project.user.service.UserService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping(path = "/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ApiResponse<List<UserResponseDto>> findAllUsers() {
        List<UserResponseDto> userResponseDto = userService.findAll();

        return ApiResponse.<List<UserResponseDto>>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(userResponseDto)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @GetMapping(path = "/{id}")
    public ApiResponse<UserResponseDto> findUserById(@PathVariable int id) {
        UserResponseDto user = userService.findById(id);

        return ApiResponse.<UserResponseDto>builder()
                .status(200)
                .success(true)
                .message("Success")
                .data(user)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PostMapping
    public ApiResponse<UserResponseDto> createUser(@RequestBody UserCreateDto userCreateDto) {
        UserResponseDto user = userService.createUser(userCreateDto);

        return ApiResponse.<UserResponseDto>builder()
                .status(200)
                .success(true)
                .message("Create user successfully")
                .data(user)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PutMapping(path = "/{id}")
    public ApiResponse<UserResponseDto> updateUser(@PathVariable int id, @RequestBody UserUpdateDto userUpdateDto) {
        UserResponseDto user = userService.updateUser(id, userUpdateDto);

        return ApiResponse.<UserResponseDto>builder()
                .status(200)
                .success(true)
                .message("Update user successfully")
                .data(user)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @DeleteMapping(path = "/{id}")
    public ApiResponse<?> deleteUser(@PathVariable int id) {
        userService.deleteUser(id);

        return ApiResponse.builder()
                .status(200)
                .success(true)
                .message("Delete user successfully")
                .data(null)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PostMapping(path = "/register")
    public ApiResponse<UserResponseDto> registerUser(@RequestBody UserRegisterDto userRegisterDto) {
        UserResponseDto user = userService.registerUser(userRegisterDto);

        return ApiResponse.<UserResponseDto>builder()
                .status(200)
                .success(true)
                .message("Register user successfully")
                .data(user)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // controller của role

    // cập nhật role (thêm role mới và xóa các role cũ)
    @PutMapping("/{id}/roles")
    public ApiResponse<UserResponseDto> updateUserRoles(@PathVariable int id,
                                                         @RequestBody RoleUpdateDto roleDto) {
        UserResponseDto user = userService.updateUserRoles(id, roleDto);
        return ApiResponse.<UserResponseDto>builder()
                .status(200)
                .success(true)
                .message("Update user roles successfully")
                .data(user)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // thêm nhiều role cho user (không xóa các role đã có)
    @PostMapping("/{id}/roles")
    public ApiResponse<UserResponseDto> addMultipleRoles(@PathVariable int id,
                                                         @RequestBody RoleUpdateDto roleDto) {
        UserResponseDto user = userService.addMultipleRoles(id, roleDto);

        return ApiResponse.<UserResponseDto>builder()
                .status(200)
                .success(true)
                .message("Update user roles successfully")
                .data(user)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // thêm role cho user (từng cái 1)
    @PostMapping("/{userId}/roles/{roleId}")
    public ApiResponse<UserResponseDto> addSingleRole(@PathVariable int userId,
                                                      @PathVariable int roleId) {
        UserResponseDto user = userService.addSingleRole(userId, roleId);

        return ApiResponse.<UserResponseDto>builder()
                .status(200)
                .success(true)
                .message("Update user roles successfully")
                .data(user)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // xóa nhiều role cho user
    @DeleteMapping("/{id}/roles")
    public ApiResponse<UserResponseDto> deleteMultipleRoles(@PathVariable int id,
                                                            @RequestBody RoleUpdateDto roleDto) {
        UserResponseDto user = userService.deleteMultipleRoles(id, roleDto);

        return ApiResponse.<UserResponseDto>builder()
                .status(200)
                .success(true)
                .message("Update user roles successfully")
                .data(user)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // xóa từng role cho user
    @DeleteMapping("/{userId}/roles/{roleId}")
    public ApiResponse<UserResponseDto> deleteSingleRole(@PathVariable int userId,
                                                         @PathVariable int roleId) {
        UserResponseDto user = userService.deleteSingleRole(userId, roleId);

        return ApiResponse.<UserResponseDto>builder()
                .status(200)
                .success(true)
                .message("Update user roles successfully")
                .data(user)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
