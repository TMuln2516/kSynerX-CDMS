package com.example.inventory.dto.respone;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateProductResponse {
    Long id;
    String sku;
    String partnerSKU;
    String productName;
    Integer assetType;
    Integer serialType;
    String unitCode;
    String unitName;
    String color;
    String size;
    String description;
    Boolean isActive;
    Long categoryId;
}
