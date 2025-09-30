package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {
    private int basicPrice;
    private int discountInWholePercentages;

    public DiscountedProduct(String productName, int basicPrice, int discountInWholePercentages) {
        super(productName);
        if (basicPrice == 0) {
            throw new IllegalArgumentException("Цена продукта не может быть равна 0.");
        }
        if (discountInWholePercentages < 0 || discountInWholePercentages > 100) {
            throw new IllegalArgumentException("Таких скидок не бывает.");
        }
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
}