package com.cuidalink.carerecipient.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class CareRecipientDTO {
    private Long id;
    private Long familyUserId;
    private String name;
    private Integer age;
    private String dependencyLevel;
    private List<String> conditions;
    private List<String> medications;
    private String notes;
    private String address;
    private Double latitude;
    private Double longitude;
}
