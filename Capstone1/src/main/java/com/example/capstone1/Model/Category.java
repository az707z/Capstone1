package com.example.capstone1.Model;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Category {
    @NotBlank
    private String id;
    @NotBlank
    @Size(min = 4)
    private String name;




}
