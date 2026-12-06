package com.example.inventory.controller;

import com.example.inventory.dto.request.CreateProductRequest;
import com.example.inventory.dto.request.UpdateProductRequest;
import com.example.inventory.dto.respone.ApiResponse;
import com.example.inventory.dto.respone.CreateProductResponse;
import com.example.inventory.dto.respone.UpdateProductResponse;
import com.example.inventory.service.ProductService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ProductController {
    ProductService productService;

    @GetMapping("/")
    public ApiResponse<List<CreateProductResponse>> getAll() {
        return ApiResponse.<List<CreateProductResponse>>builder()
                .result(productService.getAll())
                .build();
    }

    @PostMapping("/")
    public ApiResponse<CreateProductResponse> create(@RequestBody CreateProductRequest createProductRequest) {
        return ApiResponse.<CreateProductResponse>builder()
                .result(productService.create(createProductRequest))
                .build();
    }

    @PutMapping("/{productId}")
    public ApiResponse<UpdateProductResponse> update(@PathVariable Long productId, @RequestBody UpdateProductRequest updateProductRequest) {
        return ApiResponse.<UpdateProductResponse>builder()
                .result(productService.update(productId, updateProductRequest))
                .build();
    }
}
