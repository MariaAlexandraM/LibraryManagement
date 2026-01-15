package com.example.project.model;

import com.example.project.constants.Role;
import com.example.project.validators.RoleSubset;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@Entity
@Table(name = "user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", message = "Email must be in the format 'username@domain.something'")
    @Column(name = "email", unique = true)
    private String email;

    @NotNull
    @Size(min = 3, max = 100, message = "Size must be between {min} and {max}")
    @Column(name = "password")
    private String password;

    @NotNull
    @Size(min = 3, max = 100, message = "Size must be between {min} and {max}")
    @Column(name = "name")
    private String name;

    //@RoleSubset(anyOf = {Role.EMPLOYEE, Role.ADMIN, Role.STUDENT})
    @Column(name = "role")
    private Role role;
}
