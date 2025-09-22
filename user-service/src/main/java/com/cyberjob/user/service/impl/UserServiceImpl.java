package com.cyberjob.user.service.impl;

import com.cyberjob.user.dto.UserDTO;
import com.cyberjob.user.dto.UserRequestDTO;
import com.cyberjob.user.entity.User;
import com.cyberjob.user.mapper.UserMapper;
import com.cyberjob.user.producer.UserEventProducer;
import com.cyberjob.user.repository.UserRepository;
import com.cyberjob.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserEventProducer userEventProducer;

    @Override
    public UserDTO createUser(UserRequestDTO request) {
        User user = UserMapper.toEntity(request);
        User saved = userRepository.save(user);
        UserDTO dto = UserMapper.toDTO(saved);
        userEventProducer.sendUserCreated(dto);
        return dto;
    }

    @Override
    public UserDTO getUserById(Long id) {
        return userRepository.findById(id)
                .map(UserMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
        userEventProducer.sendUserDeleted(id);
    }
}
