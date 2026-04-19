package com.cuidalink.user.service;

import com.cuidalink.security.SecurityUtils;
import com.cuidalink.shared.exception.ResourceNotFoundException;
import com.cuidalink.user.dto.UpdateUserRequest;
import com.cuidalink.user.dto.UserDTO;
import com.cuidalink.user.entity.User;
import com.cuidalink.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public UserDTO getCurrentUser() {
        Long userId = SecurityUtils.getCurrentUserId();
        User user = findUserById(userId);
        return toDTO(user);
    }

    @Transactional
    public UserDTO updateCurrentUser(UpdateUserRequest request) {
        Long userId = SecurityUtils.getCurrentUserId();
        User user = findUserById(userId);

        if (request.getFirstName() != null) {
            user.setFirstName(request.getFirstName());
        }
        if (request.getLastName() != null) {
            user.setLastName(request.getLastName());
        }
        if (request.getPhone() != null) {
            user.setPhone(request.getPhone());
        }

        userRepository.save(user);
        return toDTO(user);
    }

    public User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
    }

    private UserDTO toDTO(User user) {
        return UserDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .phone(user.getPhone())
                .avatarUrl(user.getAvatarUrl())
                .roles(user.getRoles().stream()
                        .map(Enum::name)
                        .collect(Collectors.toSet()))
                .createdAt(user.getCreatedAt())
                .build();
    }
}
