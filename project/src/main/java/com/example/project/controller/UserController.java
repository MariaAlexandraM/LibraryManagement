package com.example.project.controller;

import com.example.project.dto.UserCreationDTO;
import com.example.project.dto.UserDTO;
import com.example.project.exceptions.ApiExceptionResponse;
import com.example.project.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * UserController handles all the HTTP requests related to users.
 */
@CrossOrigin
@RestController
@RequestMapping("/user")
@Tag(name = "User", description = "User Api")
@Validated
public class UserController {
    private final UserService userService;

    /**
     * Constructs a UserController with the specified UserService.
     *
     * @param userService the UserService to be used by the UserController
     */
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Handles the request to fetch all users.
     *
     * @return a ResponseEntity with the list of all users
     */
    @Operation(
            summary = "Fetch all users",
            description = "Fetches all user entities")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation")
    })
    @GetMapping // localhost:8080/users
    public ResponseEntity findAllUsers() {
        return ResponseEntity.status(HttpStatus.OK).body(userService.findAll());
    }

    /**
     * Handles the request to find a user by their email.
     *
     * @param email the email of the user to find
     * @return a ResponseEntity with the found user
     * @throws ApiExceptionResponse if the user is not found
     */
    @Operation(
            summary = "Finds user by email",
            description = "Finds the user based on the email")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "user found"),
            @ApiResponse(responseCode = "404", description = "user not found")
    })
    @GetMapping("/email/{email}")
    public ResponseEntity findUserByEmail(@PathVariable String email) throws ApiExceptionResponse {
        return ResponseEntity.status(HttpStatus.OK).body(userService.findFirstByEmail(email));
    }

    /**
     * Handles the request to find a user by their id.
     *
     * @param id the id of the user to find
     * @return a ResponseEntity with the found user
     */
    @Operation(
            summary = "Finds user by id",
            description = "Finds the user based on the id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "user found"),
            @ApiResponse(responseCode = "404", description = "user not found")
    })
    @GetMapping("/find/{id}")
    public ResponseEntity findUserById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.findUserById(id));
    }

    /**
     * Handles the request to delete a user.
     *
     * @param id the id of the user to delete
     * @return a ResponseEntity with the status of the operation
     */
    @Operation(
            summary = "Deletes user by id",
            description = "Deletes the user based on the id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation")
    })
    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteUser(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.deleteUser(id));
    }

    /**
     * Handles the request to update a user.
     *
     * @param userDto the user to update
     * @return a ResponseEntity with the updated user
     */
    @Operation(
            summary = "Updates user",
            description = "Updates the user based on the provided data")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "user updated"),
            @ApiResponse(responseCode = "404", description = "user not found")
    })
    @PutMapping
    public ResponseEntity updateUser(@RequestBody UserDTO userDto) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.updateUser(userDto));
    }

    /**
     * Handles the request to save a new user.
     *
     * @param newUser the user to save
     * @return a ResponseEntity with the saved user
     */
    @Operation(
            summary = "Saves user",
            description = "Saves a new user based on the provided data")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation")
    })
    @PostMapping
    public ResponseEntity saveNewUser(@Valid @RequestBody UserCreationDTO newUser) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.saveUser(newUser));
    }



}
