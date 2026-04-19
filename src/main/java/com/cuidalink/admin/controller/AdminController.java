package com.cuidalink.admin.controller;

import com.cuidalink.admin.dto.DashboardDTO;
import com.cuidalink.admin.service.AdminService;
import com.cuidalink.shared.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin", description = "Panel de administración")
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/dashboard")
    @Operation(summary = "Métricas generales")
    public ApiResponse<DashboardDTO> getDashboard() {
        return ApiResponse.ok(adminService.getDashboard());
    }
}
