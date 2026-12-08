package com.example.api.service;

import com.example.api.exception.HttpNotFoundException;
import com.example.api.model.entity.Category;
import com.example.api.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public Category findById(Long id){
        return categoryRepository.findById(id).orElseThrow(()->new HttpNotFoundException("Category not found"));
    }
}
