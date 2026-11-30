package com.example.demo.user.service;

import java.util.Optional;

import com.example.demo.DTO.UserDto;

public interface IUserService {

    Optional<UserDto> searchUserByEmail(String email);

    UserDto elevateToEmployer(Long userId);

    UserDto assignCompanyToEmployer(Long userId, Long companyId);

}
