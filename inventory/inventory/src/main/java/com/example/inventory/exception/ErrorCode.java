package com.example.inventory.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {

    PRODUCT_IS_EXISTED(HttpStatus.BAD_REQUEST.value(), "Product is already existed!"),
    PRODUCT_NOT_EXISTED(HttpStatus.BAD_REQUEST.value(), "Product is not existed!"),

    CATEGORY_NOT_EXISTED(HttpStatus.BAD_REQUEST.value(), "Category is not existed!"),
    ;

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
