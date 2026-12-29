package com.example.capstone1.Model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.groups.Default;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MerchantStock {
    public interface Create extends Default {}

    @NotBlank
    private String id;

    @NotBlank
    private String productid;

    @NotBlank
    private String merchantId;

    @NotNull
    @PositiveOrZero
    @Min(value = 10)
    private Integer stock;
}
