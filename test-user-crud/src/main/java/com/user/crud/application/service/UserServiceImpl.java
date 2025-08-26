package com.user.crud.application.service;

import com.user.crud.application.dto.UserDTO;
import com.user.crud.application.port.UserServicePort;
import com.user.crud.infrastructure.adapter.UserEntity;
import com.user.crud.infrastructure.adapter.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserServicePort {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDTO createUser(UserDTO userDTO, String password) {
        UserEntity user = new UserEntity(null, userDTO.getUsername(), userDTO.getEmail(), password);
        UserEntity saved = userRepository.save(user);
        return toDTO(saved);
    }

    @Override
    public UserDTO updateUser(Long id, UserDTO userDTO) {
        Optional<UserEntity> userOpt = userRepository.findById(id);
        if (userOpt.isEmpty()) return null;
        UserEntity user = userOpt.get();
        user.setUsername(userDTO.getUsername());
        user.setEmail(userDTO.getEmail());
        UserEntity updated = userRepository.save(user);
        return toDTO(updated);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public UserDTO getUserById(Long id) {
        return userRepository.findById(id).map(this::toDTO).orElse(null);
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    private UserDTO toDTO(UserEntity user) {
        return new UserDTO(user.getId(), user.getUsername(), user.getEmail());
    }
}
