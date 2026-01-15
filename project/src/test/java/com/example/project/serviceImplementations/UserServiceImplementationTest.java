package com.example.project.serviceImplementations;

import com.example.project.dto.UserDTO;
import com.example.project.mapper.UserMapper;
import com.example.project.model.User;
import com.example.project.repository.UserRepository;
import com.example.project.service.implementation.UserServiceImplementation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static com.example.project.constants.Role.STUDENT;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class UserServiceImplementationTest {
/*
    @Mock
    private UserRepository userRepository;

    private UserServiceImplementation userService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        userService = new UserServiceImplementation(userRepository, webSocketController);
    }

    @Test
    public void testFindAll() {
        User user1 = new User(1L, "mail1@a.com", "1234", "User1", STUDENT);
        User user2 = new User(2L, "mail2@a.com", "1234", "User2", STUDENT);
        when(userRepository.findAll()).thenReturn(Arrays.asList(user1, user2));

        List<UserDTO> users = userService.findAll();

        assertEquals(2, users.size());
        assertEquals(UserMapper.toDto(user1), users.get(0));
        assertEquals(UserMapper.toDto(user2), users.get(1));
    }

    @Test
    public void testFindUserById() {
        User user = new User(1L, "mail@a.com", "1234", "User", STUDENT);
        when(userRepository.findById(1L)).thenReturn(java.util.Optional.of(user));

        UserDTO userDTO = userService.findUserById(1L);

        assertEquals(UserMapper.toDto(user), userDTO);
    }*/
}