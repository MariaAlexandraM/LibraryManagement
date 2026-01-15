package com.example.project.service.implementation;

import com.example.project.controller.WebSocketController;
import com.example.project.dto.LoginDTO;
import com.example.project.dto.SuccessfulLoginDTO;
import com.example.project.dto.UserCreationDTO;
import com.example.project.dto.UserDTO;
import com.example.project.exceptions.ApiExceptionResponse;
import com.example.project.mapper.UserMapper;
import com.example.project.model.User;
import com.example.project.repository.UserRepository;
import com.example.project.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.project.constants.Role;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * UserServiceImplementation provides the concrete implementation of the UserService interface.
 */
@Service
@Transactional
public class UserServiceImplementation implements UserService {

    private final UserRepository userRepository;
    private final WebSocketController webSocketController;

    /**
     * Constructs a UserServiceImplementation with the specified UserRepository.
     *
     * @param userRepository      the UserRepository to be used by the UserServiceImplementation
     * @param webSocketController
     */
    public UserServiceImplementation(UserRepository userRepository, WebSocketController webSocketController) {
        this.userRepository = userRepository;
        this.webSocketController = webSocketController;
    }

    /**
     * Fetches all users.
     *
     * @return a list of all users
     */
    @Override
    public List<UserDTO> findAll() {
        return ((List<User>)userRepository.findAll()).stream()
                .map(UserMapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Finds a user by their id.
     *
     * @param id the id of the user to find
     * @return the found user
     */
    @Override
    public UserDTO findUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow();
        return UserMapper.toDto(user);
    }

    /**
     * Saves a user.
     *
     * @param userDto the user to be saved
     * @return the saved user
     */
    @Override
    public UserDTO saveUser(UserCreationDTO userDto) {
        User user = UserMapper.toCreationEntity(userDto);
        User savedUser = userRepository.save(user);
        return UserMapper.toDto(savedUser);
    }

    /**
     * Updates a user and checks for existence of new values.
     *
     * @param userDto the user to be updated
     * @return the updated user
     */
    @Override
    public UserDTO updateUser(UserDTO userDto) {
        boolean exists = userRepository.findById(userDto.getId()).isPresent();
        if(exists) {
            User userToBeUpdated = userRepository.findById(userDto.getId()).get();
            if(userDto.getName() != null) {
                userToBeUpdated.setName(userDto.getName());
            }
            if(userDto.getEmail() != null) {
                userToBeUpdated.setEmail(userDto.getEmail());
            }
            if(userDto.getPassword() != null) {
                userToBeUpdated.setPassword(userDto.getPassword());
            }
            if(userDto.getRole() != null) {
                userToBeUpdated.setRole(userDto.getRole());
            }
            User updatedUser = userRepository.save(userToBeUpdated);
            return UserMapper.toDto(updatedUser);
        }
        return null;
    }

    /**
     * Deletes a user.
     *
     * @param id the id of the user to delete
     * @return true if the user was deleted, false otherwise
     */
    @Override
    public boolean deleteUser(Long id) {
        boolean exists = userRepository.findById(id).isPresent();
        if(exists) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }


    /**
     * Logs in a user.
     *
     * @param dto the user to log in
     * @return the user that logged in
     * @throws ApiExceptionResponse if the login fails
     */
    @Override
    public SuccessfulLoginDTO login(LoginDTO dto) throws ApiExceptionResponse {
        String hashedPassword = hashPassword(dto.getPassword());
        User user = userRepository.findFirstByEmailAndPassword(dto.getEmail(), hashedPassword);
        if (user == null) {
            ArrayList<String> errors = new ArrayList<>();
            errors.add("Email " + dto.getEmail() + " might not exist");
            errors.add("Email and password might not match");

            throw ApiExceptionResponse.builder()
                    .errors(errors)
                    .message("Entity not found")
                    .status(HttpStatus.NOT_FOUND)
                    .build();
        }
        webSocketController.notifyLogin(dto.getEmail());
        return SuccessfulLoginDTO.builder().role(user.getRole()).id(user.getId()).build();

    }

    /**
     * Finds a user by their email.
     *
     * @param email the email of the user to find
     * @return the found user
     * @throws ApiExceptionResponse if the user is not found
     */
    @Override
    public UserDTO findFirstByEmail(String email) throws ApiExceptionResponse {
        User user = userRepository.findFirstByEmail(email);
        if (user == null) {
            throw ApiExceptionResponse.builder()
                    .errors(Collections.singletonList("No user with email " + email))
                    .message("Entity not found")
                    .status(HttpStatus.NOT_FOUND)
                    .build();
        }
        return UserMapper.toDto(user);
    }

    @Override
    public UserDTO register(UserCreationDTO userCreationDTO) {
        User existingUser = userRepository.findFirstByEmail(userCreationDTO.getEmail());
        if (existingUser != null) {
            throw new IllegalArgumentException("Email already exists");
        }
        userCreationDTO.setRole(Role.STUDENT);
        userCreationDTO.setPassword(hashPassword(userCreationDTO.getPassword()));
        User user = UserMapper.toCreationEntity(userCreationDTO);
        User savedUser = userRepository.save(user);
        return UserMapper.toDto(savedUser);
    }

    @Override
    public boolean doesEmailExist(String email) {
        return userRepository.findFirstByEmail(email) != null;
    }

    private String hashPassword(String password) { // de la un hash nu ma pot intoarce inapoi la parola initiala, dar de la criptare da
        try {
            // SHA = Sercured Hash Algorithm; 256 = formatul/lungimea (de-aia am parola de 64 char; 256 de biti = 64 * 8)
            // 1 byte = 8 biți
            // 1 byte = 1 char
            // msgdiest ii pt algoritmu asta specific?
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();

            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }

            return hexString.toString();
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

}