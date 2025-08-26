package com.user.crud.application.port;

import com.user.crud.application.dto.UserDTO;
import java.util.List;

public interface UserServicePort {
    UserDTO createUser(UserDTO userDTO, String password);
    UserDTO updateUser(Long id, UserDTO userDTO);
    void deleteUser(Long id);
    UserDTO getUserById(Long id);
    List<UserDTO> getAllUsers();
}
