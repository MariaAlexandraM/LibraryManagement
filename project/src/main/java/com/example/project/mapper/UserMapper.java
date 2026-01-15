package com.example.project.mapper;

import com.example.project.dto.UserCreationDTO;
import com.example.project.dto.UserDTO;
import com.example.project.model.User;

public class UserMapper {

    public static User toEntity(UserDTO dto) {
        return User.builder()
                .email(dto.getEmail())
                .password(dto.getPassword())
                .name(dto.getName())
                .id(dto.getId())
                .build();
    }

    public static UserDTO toDto(User user) {
        return UserDTO.builder()
                .email(user.getEmail())
                .password(user.getPassword())
                .name(user.getName())
                .id(user.getId())
                .build();
    }

    public static User toCreationEntity(UserCreationDTO dto) {
        return User.builder()
                .email(dto.getEmail())
                .password(dto.getPassword())
                .name(dto.getName())
                .role(dto.getRole())
                .build();
    }

}
