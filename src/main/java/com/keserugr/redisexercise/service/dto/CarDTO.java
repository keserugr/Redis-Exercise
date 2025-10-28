package com.keserugr.redisexercise.service.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.io.Serializable;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarDTO implements Serializable {
    public Long id;
    @NotEmpty
    public String name;
    @NotEmpty
    public String model;
    @NotEmpty
    public String make;
}
