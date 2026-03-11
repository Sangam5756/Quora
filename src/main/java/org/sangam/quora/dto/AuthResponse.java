package org.sangam.quora.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class AuthResponse {

    private Long id;
    private String username;


    private String bio;

    private String email;
}
