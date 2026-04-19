package com.cuidalink.carerecipient.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.List;

@Data
public class CreateCareRecipientRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 200)
    private String name;

    @Min(0)
    @Max(120)
    private Integer age;

    @NotBlank(message = "El nivel de dependencia es obligatorio")
    private String dependencyLevel;

    private List<String> conditions;
    private List<String> medications;
    private String notes;

    @NotBlank(message = "La dirección es obligatoria")
    private String address;

    private Double latitude;
    private Double longitude;
}
