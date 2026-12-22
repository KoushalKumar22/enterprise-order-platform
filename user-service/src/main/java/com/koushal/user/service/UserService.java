package com.koushal.user.service;

import com.koushal.user.dto.LoginRequestDto;
import com.koushal.user.dto.LoginResponseDto;
import com.koushal.user.dto.UserRegistrationRequestDto;
import com.koushal.user.dto.UserResponseDto;

import java.util.List;

public interface UserService {


    LoginResponseDto login(LoginRequestDto requestDto);

    UserResponseDto registerUser(UserRegistrationRequestDto requestDto);

    List<UserResponseDto> getAllUsers();

    void deleteUser(Long id);

}
