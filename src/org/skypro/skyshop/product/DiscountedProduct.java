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

    /* Правила для процента скидки — процент должен быть числом в диапазоне от 0 до 100 включительно.
Слово «включительно» означает, что границы диапазона 0 и 100 тоже являются правильными значениями.
Проверки по этим условиям нужно добавить в конструкторы классов. Если условия не выполняются, вам нужно выбросить
IllegalArgumentException
 с сообщением, в котором раскрыты детали о том, какое правило не сработало.*/
   // public static void checkPriceAndDiscount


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