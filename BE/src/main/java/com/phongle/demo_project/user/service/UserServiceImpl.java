package com.phongle.demo_project.user.service;

import com.phongle.demo_project.a_common.enums.ErrorCode;
import com.phongle.demo_project.a_common.exception.AppException;
import com.phongle.demo_project.user.dto.RoleUpdateDto;
import com.phongle.demo_project.user.dto.UserCreateDto;
import com.phongle.demo_project.user.dto.UserRegisterDto;
import com.phongle.demo_project.user.dto.UserResponseDto;
import com.phongle.demo_project.user.dto.UserUpdateDto;
import com.phongle.demo_project.user.entity.Role;
import com.phongle.demo_project.user.entity.User;
import com.phongle.demo_project.user.enums.RoleEnum;
import com.phongle.demo_project.user.mapper.UserMapper;
import com.phongle.demo_project.user.repository.RoleRepository;
import com.phongle.demo_project.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;

    private final RoleRepository roleRepository;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.roleRepository = roleRepository;
    }

    @Override
    public List<UserResponseDto> findAll() {
        return userMapper.toUserResponseDtoList(userRepository.findAll());
    }

    @Override
    public UserResponseDto findById(int id) {
        return userMapper.toUserResponseDto(userRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND)));
    }

    private void validateUserForCreate(UserCreateDto dto) {
        if(dto.getUsername() == null || dto.getUsername().trim().isEmpty()) {
            throw new AppException(ErrorCode.USERNAME_IS_REQUIRED);
        }

        if(dto.getEmail() == null || dto.getEmail().trim().isEmpty()) {
            throw new AppException(ErrorCode.EMAIL_IS_REQUIRED);
        }

        if(dto.getPhone_number() == null || dto.getPhone_number().trim().isEmpty()) {
            throw new AppException(ErrorCode.PHONE_NUMBER_IS_REQUIRED);
        }

        if(dto.getPassword() == null || dto.getPassword().trim().isEmpty()) {
            throw new AppException(ErrorCode.PASSWORD_IS_REQUIRED);
        }
    }

    // tạo người dùng bằng tài khoản của admin
    @Override
    public UserResponseDto createUser(UserCreateDto dto) {
        validateUserForCreate(dto);
        User user = userMapper.fromUserCreateDto(dto);

        if(dto.getRoleIds() != null && !dto.getRoleIds().isEmpty()) {
            List<Role> roles = new ArrayList<>();
            for(Integer roleId : dto.getRoleIds()) {
                Role role = roleRepository.findById(roleId)
                        .orElseThrow(() -> new AppException(ErrorCode.ROLE_NOT_FOUND));
                roles.add(role);
            }
            user.setRoles(roles);
        } else {
            Role userRole = roleRepository.findByName(RoleEnum.USER)
                    .orElseThrow(() -> new AppException(ErrorCode.ROLE_NOT_FOUND));
            user.getRoles().add(userRole);
        }
        return userMapper.toUserResponseDto(userRepository.save(user));
    }

    private void validateUserForUpdate(User userE) {
        if (userE.getEmail() == null || userE.getEmail().trim().isEmpty()) {
            throw new AppException(ErrorCode.EMAIL_IS_REQUIRED);
        }
        if (userE.getPhone_number() == null || userE.getPhone_number().trim().isEmpty()) {
            throw new AppException(ErrorCode.PHONE_NUMBER_IS_REQUIRED);
        }
        if (userE.getPassword() == null || userE.getPassword().trim().isEmpty()) {
            throw new AppException(ErrorCode.PASSWORD_IS_REQUIRED);
        }
    }

    @Override
    public UserResponseDto updateUser(int id, UserUpdateDto userDto) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        existingUser.setEmail(userDto.getEmail());
        existingUser.setPhone_number(userDto.getPhone_number());
        existingUser.setPassword(userDto.getPassword());

        if (userDto.getRoleIds() != null && !userDto.getRoleIds().isEmpty()) {
            List<Role> roles = new ArrayList<>();
            for (Integer roleId : userDto.getRoleIds()) {
                Role role = roleRepository.findById(roleId)
                        .orElseThrow(() -> new AppException(ErrorCode.ROLE_NOT_FOUND));
                roles.add(role);
            }
            existingUser.setRoles(roles);
        }

        validateUserForUpdate(existingUser);

        return userMapper.toUserResponseDto(userRepository.save(existingUser));
    }

    @Override
    public void deleteUser(int id) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        userRepository.delete(existingUser);
    }

    private void validateUserForRegister(UserRegisterDto dto) {
        if(dto.getUsername() == null || dto.getUsername().trim().isEmpty()) {
            throw new AppException(ErrorCode.USERNAME_IS_REQUIRED);
        }
        if(dto.getEmail() == null || dto.getEmail().trim().isEmpty()) {
            throw new AppException(ErrorCode.EMAIL_IS_REQUIRED);
        }
        if(dto.getPhoneNumber() == null || dto.getPhoneNumber().trim().isEmpty()) {
            throw new AppException(ErrorCode.PHONE_NUMBER_IS_REQUIRED);
        }
        if(dto.getPassword() == null || dto.getPassword().trim().isEmpty()) {
            throw new AppException(ErrorCode.PASSWORD_IS_REQUIRED);
        }
    }

    // tạo tài khoản bằng đăng ký
    @Override
    public UserResponseDto registerUser(UserRegisterDto userRegisterDto) {
        validateUserForRegister(userRegisterDto);
        User user = new User();
        user.setUsername(userRegisterDto.getUsername());
        user.setEmail(userRegisterDto.getEmail());
        user.setPhone_number(userRegisterDto.getPhoneNumber());
        user.setPassword(userRegisterDto.getPassword());

        Role userRole = roleRepository.findByName(RoleEnum.USER)
                .orElseThrow(() -> new AppException(ErrorCode.ROLE_NOT_FOUND));
        user.getRoles().add(userRole);

        return userMapper.toUserResponseDto(userRepository.save(user));
    }

    // chức năng về role

    private void addRolesToUser(User user, List<Integer> roleIds) {
        List<Role> roles = new ArrayList<>();
        for(Integer roleId : roleIds) {
            Role role = roleRepository.findById(roleId)
                    .orElseThrow(() -> new AppException(ErrorCode.ROLE_NOT_FOUND));
            roles.add(role);
        }
        user.setRoles(roles);
    }

    private void addDefaultRoleToUser(User user) {
        Role userRole = roleRepository.findByName(RoleEnum.USER)
                .orElseThrow(() -> new AppException(ErrorCode.ROLE_NOT_FOUND));
        user.getRoles().add(userRole);
    }

    @Override
    public UserResponseDto updateUserRoles(int userId, RoleUpdateDto roleDto) {
        User existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        existingUser.getRoles().clear();

        if(roleDto.getRoleIds() != null && !roleDto.getRoleIds().isEmpty()) {
            addRolesToUser(existingUser, roleDto.getRoleIds());
        } else {
            addDefaultRoleToUser(existingUser);
        }

        return userMapper.toUserResponseDto(userRepository.save(existingUser));
    }

    @Override
    public UserResponseDto addMultipleRoles(int userId, RoleUpdateDto roleDto) {
        User existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        if (roleDto.getRoleIds() != null && !roleDto.getRoleIds().isEmpty()) {
            for (Integer roleId : roleDto.getRoleIds()) {
                Role role = roleRepository.findById(roleId)
                        .orElseThrow(() -> new AppException(ErrorCode.ROLE_NOT_FOUND));
                if (!existingUser.getRoles().contains(role)) {
                    existingUser.getRoles().add(role);
                }
            }
            userRepository.save(existingUser);
        }
        return userMapper.toUserResponseDto(existingUser);
    }

    @Override
    public UserResponseDto addSingleRole(int userId, int roleId) {
        User existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new AppException(ErrorCode.ROLE_NOT_FOUND));

        if (!existingUser.getRoles().contains(role)) {
            existingUser.getRoles().add(role);
            userRepository.save(existingUser);
        }
        return userMapper.toUserResponseDto(existingUser);
    }

    @Override
    public UserResponseDto deleteMultipleRoles(int userId, RoleUpdateDto roleDto) {
        User existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        if (roleDto.getRoleIds() != null && !roleDto.getRoleIds().isEmpty()) {
            // Xóa tất cả role nằm trong danh sách roleIds
            existingUser.getRoles().removeIf(role -> roleDto.getRoleIds().contains(role.getId()));

            // Nếu user không còn role nào thì thêm mặc định USER
            if (existingUser.getRoles().isEmpty()) {
                addDefaultRoleToUser(existingUser);
            }

            userRepository.save(existingUser);
        }

        return userMapper.toUserResponseDto(existingUser);
    }

    @Override
    public UserResponseDto deleteSingleRole(int userId, int roleId) {
        User existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new AppException(ErrorCode.ROLE_NOT_FOUND));

        existingUser.getRoles().remove(role);

        userRepository.save(existingUser);

        return userMapper.toUserResponseDto(existingUser);
    }
}
