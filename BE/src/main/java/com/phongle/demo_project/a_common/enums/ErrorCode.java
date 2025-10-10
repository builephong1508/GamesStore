package com.phongle.demo_project.a_common.enums;

import lombok.Getter;

@Getter
public enum ErrorCode {

    THIS_IS_ERROR_MESSAGE(400, "This is error message"),

    // các lỗi user và role 1xxx
    USER_NOT_FOUND(1001, "User not found"),
    USERNAME_IS_REQUIRED(1002, "User username is required"),
    EMAIL_IS_REQUIRED(1003, "User email is required"),
    PHONE_NUMBER_IS_REQUIRED(1004, "User phone number is required"),
    PASSWORD_IS_REQUIRED(1005, "User password is required"),
    ROLE_NOT_FOUND(1006, "User role not found"),


    // các lỗi discount 2xxx
    DISCOUNT_NOT_FOUND(2001, "Discount not found"),
    DISCOUNT_CODE_IS_REQUIRED(2002, "Discount code is required"),
    DISCOUNT_PERCENT_DISCOUNT_IS_REQUIRED(2003, "Discount percent discount is required"),
    DISCOUNT_PERCENT_DISCOUNT_MUST_BE_BETWEEN_0_AND_100(2004, "Discount percent discount must be between 0 and 100"),

    // các lỗi category 3xxx
    CATEGORY_NOT_FOUND(3001, "Category not found"),
    CATEGORY_NAME_IS_REQUIRED(3002, "Category name is required"),

    // các lỗi product 4xxx
    PRODUCT_NOT_FOUND(4001, "Product not found"),
    PRODUCT_NAME_IS_REQUIRED(4002, "Product name is required"),
    PRODUCT_PRICE_IS_REQUIRED(4003, "Product price is required"),
    PRODUCT_DESCRIPTION_IS_REQUIRED(4004, "Product description is required"),
    PRODUCT_IMAGE_URL_IS_REQUIRED(4005, "Product image url is required"),
    PRODUCT_CATEGORY_IS_REQUIRED(4006, "Product category is required"),
    PRODUCT_CATEGORY_NOT_FOUND(4007, "Product category not found"),
    PRODUCT_CATEGORY_MUST_BE_BETWEEN_0_AND_100(4008, "Product category must be between 0 and 100"),

    // các lỗi address 5xxx
    ADDRESS_NOT_FOUND(5001, "Address not found"),
    ADDRESS_ID_IS_REQUIRED(5002, "Address id is required"),
    ADDRESS_CITY_IS_REQUIRED(5003, "Address city is required"),
    ADDRESS_DISTRICT_IS_REQUIRED(5004, "Address district is required"),
    ADDRESS_STREET_IS_REQUIRED(5005, "Address street is required"),
    ADDRESS_WARD_IS_REQUIRED(5006, "Address ward is required"),
    ADDRESS_HOUSE_NUMBER_IS_REQUIRED(5007, "Address house number is required"),
    ADDRESS_USER_ID_IS_REQUIRED(5008, "Address user id is required"),

    ;

    private final String message;
    private final Integer status;

    ErrorCode(Integer status, String message) {
        this.message = message;
        this.status = status;
    }
}
