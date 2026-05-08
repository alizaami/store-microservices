package com.superstore.product_service.enums;

public enum ProductStatus {

    ACTIVE(1),
    OUT_OF_STOCK(2),
    DISCONTINUED(3),
    DRAFT(4);

    int value;

    ProductStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public ProductStatus getByValue(int value) {
        for (ProductStatus item : ProductStatus.values()) {
            if (item.getValue() == value) {
                return item;
            }
        }
        return null;
    }
}
