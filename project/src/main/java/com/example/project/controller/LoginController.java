package com.example.project.controller;

import com.example.project.dto.LoginDTO;
import com.example.project.dto.SuccessfulLoginDTO;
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
 * LoginController handles all the HTTP requests related to login.
 */
@CrossOrigin
@RestController
@Tag(name = "Login", description = "Login Api")
@RequestMapping("/login")
public class LoginController {
    private final UserService userService;

    /**
     * Constructs an AuthController with the specified UserService.
     *
     * @param userService the UserService to be used by the AuthController
     */
    public LoginController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Handles the login request.
     *
     * @param auth contains the username and password for authentication
     * @return a ResponseEntity with the login response
     */
    @Operation(
            summary = "Login operation",
            description = "Does the login operation based on the credentials provided")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation")
    })
    @PostMapping
    public ResponseEntity login(@RequestBody LoginDTO auth) {
        try {
            SuccessfulLoginDTO successfulLoginDTO = userService.login(auth);
            return ResponseEntity.status(HttpStatus.OK).body(successfulLoginDTO);
        } catch (ApiExceptionResponse e) {
            return ResponseEntity.status(e.getStatus()).body(e);
        }
    }
}