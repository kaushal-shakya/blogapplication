package com.kaushal.blogapplication.services;

import com.kaushal.blogapplication.dto.UserDTO;

import java.util.List;

public interface UserService {
    UserDTO createUser(UserDTO user);

    UserDTO updateUser(UserDTO userDTO, Long userId);

    List<UserDTO> getAllUser();

    UserDTO getUserById(Long userId);

    void deleteUser(Long userId);
}
