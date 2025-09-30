package org.skypro.skyshop.product;

import org.skypro.skyshop.Searchable;

import java.util.Objects;


public abstract class Product implements Searchable {

    protected String productName;

    public Product(String productName) {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Название продукта не может быть пустым.");
        }
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    public abstract int getPrice();

    public boolean isSpecial() {
        return false;
    }

    @Override
    public String getContentType() {
        return "PRODUCT";
    }

    @Override
    public String getObjectName() {
        return productName;
    }

    @Override
    public String toString() {
        return "<" + productName + ">: <" + getPrice() + ">";
    }

    public String searchTerm() {
        return "Название товара: " + productName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Product other)) return false;
        return productName.equals(other.productName);
    }

    @Override
    public int hashCode() {
        return productName.hashCode();
    }

}