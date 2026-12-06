package com.example.inventory.service;

import com.example.inventory.dto.request.CreateProductRequest;
import com.example.inventory.dto.request.UpdateProductRequest;
import com.example.inventory.dto.respone.CreateProductResponse;
import com.example.inventory.dto.respone.UpdateProductResponse;
import com.example.inventory.entity.Product;
import com.example.inventory.exception.ErrorCode;
import com.example.inventory.exception.MyException;
import com.example.inventory.repository.CategoryRepository;
import com.example.inventory.repository.ProductRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ProductService {
    ProductRepository productRepository;
    CategoryRepository categoryRepository;
    WebhookService webhookService;

    @Scheduled(fixedDelay = 30000)
    public List<CreateProductResponse> getAll() {
        List<CreateProductResponse> createProductResponseList = productRepository.findAll()
                .stream()
                .map(product -> CreateProductResponse.builder()
                        .id(product.getId())
                        .sku(product.getSku())
                        .partnerSKU(product.getPartnerSKU())
                        .productName(product.getProductName())
                        .assetType(product.getAssetType())
                        .serialType(product.getSerialType())
                        .unitCode(product.getUnitCode())
                        .unitName(product.getUnitName())
                        .color(product.getColor())
                        .size(product.getSize())
                        .description(product.getDescription())
                        .isActive(product.getIsActive())
                        .categoryId(product.getCategory() != null ? product.getCategory().getId(): null)
                        .build())
                .toList();

        for (CreateProductResponse product : createProductResponseList) {
            webhookService.sendProductWebhook(product);
        }

        return createProductResponseList;
    }

    public CreateProductResponse create(CreateProductRequest createProductRequest) {
        var existedBySku = productRepository.existsBySku(createProductRequest.getSku());
        if (existedBySku) {
            throw new MyException(ErrorCode.PRODUCT_IS_EXISTED);
        }

        var productInfo = Product.builder()
                .sku(createProductRequest.getSku())
                .partnerSKU(createProductRequest.getPartnerSKU())
                .productName(createProductRequest.getProductName())
                .assetType(createProductRequest.getAssetType())
                .serialType(createProductRequest.getSerialType())
                .unitCode(createProductRequest.getUnitCode())
                .unitName(createProductRequest.getUnitName())
                .color(createProductRequest.getColor())
                .size(createProductRequest.getSize())
                .description(createProductRequest.getDescription())
                .isActive(createProductRequest.getIsActive())
                .category(categoryRepository.findById(createProductRequest.getCategoryId()).orElseThrow(
                        () -> new MyException(ErrorCode.CATEGORY_NOT_EXISTED)
                ))
                .build();

        var product = productRepository.save(productInfo);
        var response = CreateProductResponse.builder()
                .id(product.getId())
                .sku(product.getSku())
                .partnerSKU(product.getPartnerSKU())
                .productName(product.getProductName())
                .assetType(product.getAssetType())
                .serialType(product.getSerialType())
                .unitCode(product.getUnitCode())
                .unitName(product.getUnitName())
                .color(product.getColor())
                .size(product.getSize())
                .description(product.getDescription())
                .isActive(product.getIsActive())
                .categoryId(product.getCategory().getId())
                .build();

        webhookService.sendProductWebhook(response);

        return response;
    }

    public UpdateProductResponse update(Long productId, UpdateProductRequest updateProductRequest) {
        var productInfo = productRepository.findById(productId).orElseThrow(
                () -> new MyException(ErrorCode.PRODUCT_NOT_EXISTED)
        );

        productInfo.setSku(updateProductRequest.getSku());
        productInfo.setPartnerSKU(updateProductRequest.getPartnerSKU());
        productInfo.setProductName(updateProductRequest.getProductName());
        productInfo.setAssetType(updateProductRequest.getAssetType());
        productInfo.setSerialType(updateProductRequest.getSerialType());
        productInfo.setUnitCode(updateProductRequest.getUnitCode());
        productInfo.setUnitName(updateProductRequest.getUnitName());
        productInfo.setColor(updateProductRequest.getColor());
        productInfo.setSize(updateProductRequest.getSize());
        productInfo.setDescription(updateProductRequest.getDescription());
        productInfo.setIsActive(updateProductRequest.getIsActive());
        productInfo.setCategory(categoryRepository.findById(updateProductRequest.getCategoryId()).orElseThrow());

        var product = productRepository.save(productInfo);
        var response = CreateProductResponse.builder()
                .id(product.getId())
                .sku(product.getSku())
                .partnerSKU(product.getPartnerSKU())
                .productName(product.getProductName())
                .assetType(product.getAssetType())
                .serialType(product.getSerialType())
                .unitCode(product.getUnitCode())
                .unitName(product.getUnitName())
                .color(product.getColor())
                .size(product.getSize())
                .description(product.getDescription())
                .isActive(product.getIsActive())
                .categoryId(product.getCategory().getId())
                .build();

        webhookService.sendProductWebhook(response);
        return UpdateProductResponse.builder()
                .id(product.getId())
                .sku(product.getSku())
                .partnerSKU(product.getPartnerSKU())
                .productName(product.getProductName())
                .assetType(product.getAssetType())
                .serialType(product.getSerialType())
                .unitCode(product.getUnitCode())
                .unitName(product.getUnitName())
                .color(product.getColor())
                .size(product.getSize())
                .description(product.getDescription())
                .isActive(product.getIsActive())
                .categoryId(product.getCategory().getId())
                .build();
    }
}
