package com.keserugr.redisexercise.service.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Set;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO implements Serializable {

    @NotEmpty
    private String name;

    @NotEmpty
    private String mail;

    @NotEmpty
    @Size(min = 6, max = 20)
    private String password;

    private Integer age;

    private Set<String> authorities;
}
