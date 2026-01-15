package com.example.project.controller;

import com.example.project.dto.UserCreationDTO;
import com.example.project.dto.UserDTO;
import com.example.project.exceptions.ApiExceptionResponse;
import com.example.project.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * RegisterController handles all the HTTP requests related to registration.
 */
@CrossOrigin
@RestController
@Tag(name = "Register", description = "Register Api")
@RequestMapping("/register")
public class RegisterController {
    private final UserService userService;

    /**
     * Constructs a RegisterController with the specified UserService.
     *
     * @param userService the UserService to be used by the RegisterController
     */
    public RegisterController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Handles the registration request.
     *
     * @param userCreationDTO contains the user details for registration
     * @return a ResponseEntity with the registration response
     */
    @Operation(
            summary = "Registration operation",
            description = "Does the registration operation based on the details provided")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation")
    })
    @PostMapping
    public ResponseEntity register(@RequestBody UserCreationDTO userCreationDTO) {
//        if (userService.doesEmailExist(userCreationDTO.getEmail())) {
//            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already in use");
//        }
        try {
            UserDTO userDTO = userService.register(userCreationDTO);
            return ResponseEntity.status(HttpStatus.OK).body(userDTO);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/checkEmail/{email}")
    public ResponseEntity checkEmailExists(@PathVariable String email) {
        boolean emailExists = userService.doesEmailExist(email);
        if (emailExists) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
        } else {
            return ResponseEntity.status(HttpStatus.OK).body("Email does not exist");
        }
    }

}