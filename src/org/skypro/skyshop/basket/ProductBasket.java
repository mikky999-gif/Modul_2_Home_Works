package org.skypro.skyshop.basket;

import java.util.ArrayList;
import java.util.List;
import org.skypro.skyshop.product.Product;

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
        int cost = 0;
        for (int i = 0; i < count; i++) {
            cost += products[i].getProductCost();
        }
        return cost;
    }


    public void printTheBasket() {
        if (count == 0) {
            System.out.println("в корзине пусто");
        } else {
            for (int i = 0; i < count; i++) {
                System.out.printf("%s: %d%n", products[i].getProductName(), products[i].getProductCost());
            }
            System.out.printf("Итого: %d%n", calculateTotalAmount());
        }
    }

    public boolean findProductInTheBasket(String name) {
        for (int i = 0; i < count; i++) {
            if (name.equals(products[i].getProductName())) {
                System.out.println(name + " - товар есть в корзине");
                return true;

            }
        }
        System.out.println(name + " - товар отсутствует в корзине");
        return false;
    }

    public void clearBasket() {
        for (int i = 0; i < count; i++) {
            products[i] = null;
        }
        count = 0;
        System.out.println("Корзина очищена");
    }
}