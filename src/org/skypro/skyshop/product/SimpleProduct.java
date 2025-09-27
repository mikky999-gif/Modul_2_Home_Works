package org.skypro.skyshop.product;

public class SimpleProduct extends Product {
    private int price;

    public SimpleProduct(String productName, int price) {
        super(productName);
        if (price == 0) {
            throw new IllegalArgumentException("Цена продукта не может быть равна 0.");
        }
        this.price = price;
    }
    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public boolean isSpecial() {
        return false;
    }
}