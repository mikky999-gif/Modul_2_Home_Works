package org.skypro.skyshop.basket;
import org.skypro.skyshop.product.*;

public class ProductBasket {

    private static final int MAX_SIZE = 3;

    private Product[] products = new Product[MAX_SIZE];
    private int count = 0;

    public void addProductIntoTheBasket(Product product) {
        if (count >= MAX_SIZE) {
            throw new IllegalStateException("Корзина переполнена.");
        }
        products[count++] = product;
    }

    public int calculateTotalAmount() {
        int totalSum = 0;
        for (int i = 0; i < count; i++) {
            totalSum += products[i].getPrice();
        }
        return totalSum;
    }

    public int specialProductsCount() {
        int totalSpecialCount = 0;
        for (int i = 0; i < count; i++) {
            if (products[i].isSpecial()) {
                totalSpecialCount++;
            }
        }
        return totalSpecialCount;
    }

    public void printTheBasket() {
        if (count == 0) {
            System.out.println("В корзине пусто");
        } else {
            for (int i = 0; i < count; i++) {
                System.out.println(products[i]);
            }
            System.out.println("Итого: <" + calculateTotalAmount() + ">");
            System.out.println("Специальных товаров: <" + specialProductsCount() + ">");
        }
    }
}