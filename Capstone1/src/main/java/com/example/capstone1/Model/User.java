package com.example.capstone1.Model;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.ToString;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {
    @NotBlank
    private String id;
    @NotBlank
    @Size(min = 6)
    private String username;
    @NotBlank
    @Size(min = 7)
    @Pattern(regexp = "(?=.*\\p{L})(?=.*\\p{Nd}).+", message = "Password must contain letters and digits.")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ToString.Exclude
    private String password;
    @NotBlank
    @Email
    private String email;
    @NotBlank
    @Pattern(regexp = "(Admin|Customer)$")
    private String role;
    @NotNull
    @Positive
    private Double balance;
}
