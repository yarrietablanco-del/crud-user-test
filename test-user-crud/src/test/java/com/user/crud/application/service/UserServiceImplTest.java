package com.user.crud.application.service;

import com.user.crud.application.dto.UserDTO;
import com.user.crud.infrastructure.adapter.UserEntity;
import com.user.crud.infrastructure.adapter.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceImplTest {
    @Mock
    private UserRepository userRepository;
    @InjectMocks
    private UserServiceImpl userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateUser() {
        UserEntity user = new UserEntity(null, "test", "test@mail.com", "pass");
        UserEntity savedUser = new UserEntity(1L, "test", "test@mail.com", "pass");
        when(userRepository.save(any(UserEntity.class))).thenReturn(savedUser);
        UserDTO dto = new UserDTO(null, "test", "test@mail.com");
        UserDTO result = userService.createUser(dto, "pass");
        assertNotNull(result);
        assertEquals("test", result.getUsername());
    }

    @Test
    void testUpdateUser() {
        UserEntity user = new UserEntity(1L, "test", "test@mail.com", "pass");
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.save(any(UserEntity.class))).thenReturn(user);
        UserDTO dto = new UserDTO(1L, "updated", "updated@mail.com");
        UserDTO result = userService.updateUser(1L, dto);
        assertNotNull(result);
        assertEquals("updated", result.getUsername());
    }

    @Test
    void testDeleteUser() {
        doNothing().when(userRepository).deleteById(1L);
        userService.deleteUser(1L);
        verify(userRepository, times(1)).deleteById(1L);
    }

    @Test
    void testGetUserById() {
        UserEntity user = new UserEntity(1L, "test", "test@mail.com", "pass");
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        UserDTO result = userService.getUserById(1L);
        assertNotNull(result);
        assertEquals("test", result.getUsername());
    }

    @Test
    void testGetAllUsers() {
        UserEntity user1 = new UserEntity(1L, "test1", "test1@mail.com", "pass");
        UserEntity user2 = new UserEntity(2L, "test2", "test2@mail.com", "pass");
        when(userRepository.findAll()).thenReturn(Arrays.asList(user1, user2));
        assertEquals(2, userService.getAllUsers().size());
    }
}
