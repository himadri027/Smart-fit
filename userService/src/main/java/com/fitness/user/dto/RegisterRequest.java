package com.fitness.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.security.PrivateKey;

@Data
public class RegisterRequest {

    @NotBlank(message = "Email required")
    @Email( message = "Invalid email format")
    private String email ;
    private String keycloakId ;

    @NotBlank( message =  "Password required")
    @Size( min = 6 , message = "Password should be atleast 6 character")
    private String password ;


    private String firstName ;
    private String lastName;
}
