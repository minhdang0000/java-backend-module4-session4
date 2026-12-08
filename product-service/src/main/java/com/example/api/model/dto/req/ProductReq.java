package com.example.api.model.dto.req;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ProductReq {
    @NotBlank
    private String name;
    @NotNull
    @Positive
    private Double price;
    @NotNull
    @Positive
    private Integer stock;
    private Long categoryId;
}
