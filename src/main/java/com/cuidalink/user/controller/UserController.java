package com.cuidalink.user.controller;

import com.cuidalink.shared.dto.ApiResponse;
import com.cuidalink.user.dto.UpdateUserRequest;
import com.cuidalink.user.dto.UserDTO;
import com.cuidalink.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Tag(name = "Usuarios", description = "Gestión del perfil de usuario")
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    @Operation(summary = "Obtener perfil actual")
    public ApiResponse<UserDTO> getMe() {
        return ApiResponse.ok(userService.getCurrentUser());
    }

    @PutMapping("/me")
    @Operation(summary = "Actualizar perfil")
    public ApiResponse<UserDTO> updateMe(@Valid @RequestBody UpdateUserRequest request) {
        return ApiResponse.ok(userService.updateCurrentUser(request));
    }
}
