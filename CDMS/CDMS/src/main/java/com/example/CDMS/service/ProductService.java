package com.example.CDMS.service;

import com.example.CDMS.dto.request.ProductRequest;
import com.example.CDMS.entity.Product;
import com.example.CDMS.repository.CategoryRepository;
import com.example.CDMS.repository.ProductRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class ProductService {
    ProductRepository productRepository;
    CategoryRepository categoryRepository;
    HashService hashService;

    @Transactional
    public void syncProduct(ProductRequest productRequest) {
        var hashData = Product.builder()
                .sku(productRequest.getSku())
                .partnerSKU(productRequest.getPartnerSKU())
                .productName(productRequest.getProductName())
                .assetType(productRequest.getAssetType())
                .serialType(productRequest.getSerialType())
                .unitCode(productRequest.getUnitCode())
                .unitName(productRequest.getUnitName())
                .color(productRequest.getColor())
                .size(productRequest.getSize())
                .description(productRequest.getDescription())
                .isActive(productRequest.getIsActive())
                .category(categoryRepository.findById(productRequest.getCategoryId()).orElseThrow())
                .build();

        String productHash = hashService.generateHash(hashData);
        boolean isExistedBySKU = productRepository.existsBySku(productRequest.getSku());

        if (!isExistedBySKU) {
            var newProduct = Product.builder()
                    .sku(productRequest.getSku())
                    .partnerSKU(productRequest.getPartnerSKU())
                    .productName(productRequest.getProductName())
                    .assetType(productRequest.getAssetType())
                    .serialType(productRequest.getSerialType())
                    .unitCode(productRequest.getUnitCode())
                    .unitName(productRequest.getUnitName())
                    .color(productRequest.getColor())
                    .size(productRequest.getSize())
                    .description(productRequest.getDescription())
                    .isActive(productRequest.getIsActive())
                    .category(categoryRepository.findById(productRequest.getCategoryId())
                            .orElseThrow())
                    .dataHash(productHash)
                    .build();

            productRepository.save(newProduct);

            log.info("Product created successfully!");
        } else {
            var existingProduct = productRepository.findBySku(productRequest.getSku())
                    .orElseThrow();
            if (productHash.equals(existingProduct.getDataHash())) {
                log.info("Product unchanged!");
                return;
            }

            existingProduct.setPartnerSKU(productRequest.getPartnerSKU());
            existingProduct.setProductName(productRequest.getProductName());
            existingProduct.setAssetType(productRequest.getAssetType());
            existingProduct.setSerialType(productRequest.getSerialType());
            existingProduct.setUnitCode(productRequest.getUnitCode());
            existingProduct.setUnitName(productRequest.getUnitName());
            existingProduct.setColor(productRequest.getColor());
            existingProduct.setSize(productRequest.getSize());
            existingProduct.setDescription(productRequest.getDescription());
            existingProduct.setIsActive(productRequest.getIsActive());
            existingProduct.setCategory(
                    categoryRepository.findById(productRequest.getCategoryId())
                            .orElseThrow()
            );
            existingProduct.setDataHash(productHash);

            productRepository.save(existingProduct);

            log.info("Product updated successfully!");
        }
    }
}
