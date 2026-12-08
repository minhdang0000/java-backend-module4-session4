package com.example.api.model.dto.res;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ProductRes {
    private Long id;
    private String name;
    private Double price;
    private Integer stock;
    private CategoryRes category;
}
