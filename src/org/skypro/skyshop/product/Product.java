package org.skypro.skyshop.product;

public abstract class Product {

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
}