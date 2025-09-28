package org.skypro.skyshop.basket;
import org.skypro.skyshop.product.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ProductBasket {

    private List<Product> products = new ArrayList<>();

    public void addProductIntoTheBasket(Product product) {
        products.add(product);
    }

    public int calculateTotalAmount() {
        int totalSum = 0;
        for (Product p : products) {
            totalSum += p.getPrice();
        }
        return totalSum;
    }

    public int specialProductsCount() {
        int totalSpecialCount = 0;
        for (Product p : products) {
            if (p.isSpecial()) {
                totalSpecialCount++;
            }
        }
        return totalSpecialCount;
    }

    public void printTheBasket() {
        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
        } else {
            for (Product p : products) {
                System.out.println(p);
            }
            System.out.println("Итого: <" + calculateTotalAmount() + ">");
            System.out.println("Специальных товаров: <" + specialProductsCount() + ">");
        }
    }

    public List<Product> deleteFromBasket(String name) {
        List<Product> deletedProducts = new ArrayList<>();
        Iterator<Product> iterator = products.iterator();
        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getProductName().equals(name)) {
                iterator.remove();
                deletedProducts.add(product);
                System.out.println(deletedProducts + ": товар удален из корзины");
            }
        }
        return deletedProducts;
    }
}