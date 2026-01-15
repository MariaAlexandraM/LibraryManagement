package com.example.project.service;

import com.example.project.dto.LoginDTO;
import com.example.project.dto.SuccessfulLoginDTO;
import com.example.project.dto.UserCreationDTO;
import com.example.project.dto.UserDTO;
import com.example.project.exceptions.ApiExceptionResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface UserService {
    List<UserDTO> findAll();
    UserDTO findUserById(Long id);
    UserDTO saveUser(UserCreationDTO userDto);
    UserDTO updateUser(UserDTO userDto);
    boolean deleteUser(Long id);
    SuccessfulLoginDTO login(LoginDTO dto) throws ApiExceptionResponse;
    UserDTO findFirstByEmail(String email) throws ApiExceptionResponse;

    UserDTO register(UserCreationDTO userCreationDTO);

    boolean doesEmailExist(String email);
}