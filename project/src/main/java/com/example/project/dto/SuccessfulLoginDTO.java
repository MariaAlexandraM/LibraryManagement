package com.example.project.dto;

import com.example.project.constants.Role;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class SuccessfulLoginDTO {
    private Long id;
    private Role role;
}