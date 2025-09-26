package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {
    private int basicPrice;
    private int discountInWholePercentages;

    public DiscountedProduct(String productName, int basicPrice, int discountInWholePercentages) {
        super(productName);
        this.basicPrice = basicPrice;
        this.discountInWholePercentages = discountInWholePercentages;
    }

    @Override
    public int getPrice() {
        return basicPrice - ((basicPrice * discountInWholePercentages) / 100);
    }

    @Override
    public String toString() {
        return "<" + productName + " со скидкой>: <" + getPrice() + "> (<" + discountInWholePercentages + ">%)";
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public String getContentType() {
        return "PRODUCT";
    }

    @Override
    public String getObjectName() {
        return "";
    }

    @Override
    public String getStringRepresentation() {
        return super.getStringRepresentation();
    }
}