package org.skypro.skyshop.product;

import org.skypro.skyshop.Searchable;

public abstract class Product implements Searchable {

    protected String productName;

    public Product (String productName) {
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
    public String toString() {
        return "<" + productName + ">: <" + getPrice() + ">";
    }

    public String searchTerm() {
        return "Название товара: " + productName;
    }

    public String getContentTipe() {
        return "Тип товара: PRODUCT";
    }

    @Override
    public String getObjectName() {
        return productName;
    }
}