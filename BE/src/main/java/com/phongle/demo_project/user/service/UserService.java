package com.phongle.demo_project.user.service;

import com.phongle.demo_project.user.dto.RoleUpdateDto;
import com.phongle.demo_project.user.dto.UserCreateDto;
import com.phongle.demo_project.user.dto.UserRegisterDto;
import com.phongle.demo_project.user.dto.UserResponseDto;
import com.phongle.demo_project.user.dto.UserUpdateDto;

import java.util.List;

public interface UserService {
    List<UserResponseDto> findAll();
    UserResponseDto findById(int id);
    UserResponseDto createUser(UserCreateDto user);
    UserResponseDto updateUser(int id, UserUpdateDto user);
    void deleteUser(int id);

    UserResponseDto registerUser(UserRegisterDto user);

    // Role Management - 5 operations
    UserResponseDto updateUserRoles(int userId, RoleUpdateDto roleDto);    // PUT - Replace all
    UserResponseDto addMultipleRoles(int userId, RoleUpdateDto roleDto);    // POST - Add multiple
    UserResponseDto addSingleRole(int userId, int roleId);                  // POST - Add single
    UserResponseDto deleteMultipleRoles(int userId, RoleUpdateDto roleDto); // DELETE - Remove multiple
    UserResponseDto deleteSingleRole(int userId, int roleId);               // DELETE - Remove single
}
