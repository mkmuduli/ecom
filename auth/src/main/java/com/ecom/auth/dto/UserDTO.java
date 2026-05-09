package com.ecom.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserDTO {
    private String name;

    @NotNull(message = "Email is mandatory")
    @Email(message = "Email should be valid")
    private String email;
    
    // Default constructor
    public UserDTO() {}
    
    // Parameterized constructor
    public UserDTO(String name, String email) {
        this.name = name;
        this.email = email;
    }
}