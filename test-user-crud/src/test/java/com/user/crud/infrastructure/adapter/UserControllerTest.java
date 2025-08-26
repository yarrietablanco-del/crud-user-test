package com.user.crud.infrastructure.adapter;

import com.user.crud.application.dto.UserDTO;
import com.user.crud.application.port.UserServicePort;
import com.user.crud.application.service.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserControllerTest {
    @Mock
    private UserServiceImpl userService;
    @InjectMocks
    private UserController userController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createUser_shouldReturn400IfNullOrEmpty() {
        ResponseEntity<?> response1 = userController.createUser(null, "password");
        ResponseEntity<?> response2 = userController.createUser(new UserDTO(null, null, null), "password");
        ResponseEntity<?> response3 = userController.createUser(new UserDTO(null, "", ""), "");
        assertEquals(HttpStatus.BAD_REQUEST, response1.getStatusCode());
        assertEquals(HttpStatus.BAD_REQUEST, response2.getStatusCode());
        assertEquals(HttpStatus.BAD_REQUEST, response3.getStatusCode());
    }

    @Test
    void createUser_shouldReturn200IfValid() {
        UserDTO dto = new UserDTO(null, "john", "john@email.com");
        when(userService.createUser(any(), anyString())).thenReturn(dto);
        ResponseEntity<?> response = userController.createUser(dto, "password");
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(dto, response.getBody());
    }

    @Test
    void updateUser_shouldReturn400IfNullOrEmpty() {
        ResponseEntity<?> response1 = userController.updateUser(1L, null);
        ResponseEntity<?> response2 = userController.updateUser(1L, new UserDTO(1L, null, null));
        assertEquals(HttpStatus.BAD_REQUEST, response1.getStatusCode());
        assertEquals(HttpStatus.BAD_REQUEST, response2.getStatusCode());
    }

    @Test
    void updateUser_shouldReturn404IfNotFound() {
        when(userService.updateUser(eq(1L), any())).thenReturn(null);
        ResponseEntity<?> response = userController.updateUser(1L, new UserDTO(1L, "john", "john@email.com"));
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void updateUser_shouldReturn200IfValid() {
        UserDTO dto = new UserDTO(1L, "john", "john@email.com");
        when(userService.updateUser(eq(1L), any())).thenReturn(dto);
        ResponseEntity<?> response = userController.updateUser(1L, dto);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(dto, response.getBody());
    }

    @Test
    void getUser_shouldReturn404IfNotFound() {
        when(userService.getUserById(1L)).thenReturn(null);
        ResponseEntity<?> response = userController.getUser(1L);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void getUser_shouldReturn200IfFound() {
        UserDTO dto = new UserDTO(1L, "john", "john@email.com");
        when(userService.getUserById(1L)).thenReturn(dto);
        ResponseEntity<?> response = userController.getUser(1L);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(dto, response.getBody());
    }

    @Test
    void getAllUsers_shouldReturnList() {
        when(userService.getAllUsers()).thenReturn(Collections.emptyList());
        ResponseEntity<?> response = userController.getAllUsers();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody() instanceof java.util.List);
    }
}
