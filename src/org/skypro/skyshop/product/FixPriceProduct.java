package org.skypro.skyshop.product;

public class FixPriceProduct extends Product {

    private static final int FIX_PRICE_PRODUCT = 50;
    private static int fixPriceProduct = FIX_PRICE_PRODUCT;

    public FixPriceProduct(String productName) {
        super(productName);
    }

    @Override
    public int getPrice() {
        return FIX_PRICE_PRODUCT;
    }
    @Override
    public String toString() {
        return "<" + productName + " c фиксированной ценой>: Фиксированная цена <" + FIX_PRICE_PRODUCT + ">";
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
        return productName;
    }

    @Override
    public String getStringRepresentation() {
        return super.getStringRepresentation();
    }
}