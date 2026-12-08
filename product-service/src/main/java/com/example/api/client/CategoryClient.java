package com.example.api.client;

import com.example.api.model.dto.res.CategoryRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "category-service",
        path = "/api/v1/categories"
)
public interface CategoryClient {
    @GetMapping("/{id}")
    CategoryRes findById(@PathVariable Long id);
}
