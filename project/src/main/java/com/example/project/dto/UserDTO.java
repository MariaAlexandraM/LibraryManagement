package com.example.project.dto;

import com.example.project.constants.Role;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
@Builder
public class UserDTO {
    private Long id;
    @NotNull
    @Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", message = "Email must be in the format 'username@domain.something'")
    private String email;

    @NotNull
    @Size(min = 3, max = 100, message = "Size must be between {min} and {max}")
    private String password;

    @NotNull
    @Size(min = 3, max = 100, message = "Size must be between {min} and {max}")
    private String name;

    private Role role;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserDTO userDTO = (UserDTO) o;
        return Objects.equals(id, userDTO.id) &&
                Objects.equals(email, userDTO.email) &&
                Objects.equals(role, userDTO.role);
    }
}
