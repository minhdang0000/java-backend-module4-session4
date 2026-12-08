package com.example.api.service;

import com.example.api.client.CategoryClient;
import com.example.api.model.dto.req.ProductReq;
import com.example.api.model.dto.res.CategoryRes;
import com.example.api.model.dto.res.ProductRes;
import com.example.api.model.entity.Product;
import com.example.api.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryClient categoryClient;

    public List<ProductRes> getAllProducts(){
        return productRepository.findAll().stream().map(
                p->new ProductRes(
                        p.getId(),
                        p.getName(),
                        p.getPrice(),
                        p.getStock(),
                        categoryClient.findById(p.getCategoryId())
                )
        ).toList();
    }

    public ProductRes addNewProduct(ProductReq req){
        CategoryRes category = categoryClient.findById(req.getCategoryId());
        Product product = Product.builder()
                .name(req.getName())
                .price(req.getPrice())
                .stock(req.getStock())
                .categoryId(req.getCategoryId())
                .build();
        product = productRepository.save(product);
        return new ProductRes(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStock(),
                category
        );
    }
}
