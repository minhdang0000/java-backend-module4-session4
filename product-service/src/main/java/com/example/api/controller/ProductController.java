package com.example.api.controller;

import com.example.api.model.dto.req.ProductReq;
import com.example.api.model.dto.res.ProductRes;
import com.example.api.model.entity.Product;
import com.example.api.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductRes>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @PostMapping
    public ResponseEntity<ProductRes> createProduct(@Valid @RequestBody ProductReq productReq) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.addNewProduct(productReq));
    }

}
