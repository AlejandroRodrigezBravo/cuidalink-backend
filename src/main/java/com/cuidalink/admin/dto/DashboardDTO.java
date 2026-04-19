package com.cuidalink.admin.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DashboardDTO {
    private long totalUsers;
    private long totalCaregivers;
    private long totalFamilies;
    private long totalBookings;
    private long activeBookings;
    private long pendingVerifications;
}
