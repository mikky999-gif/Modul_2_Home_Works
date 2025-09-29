package org.skypro.skyshop.basket;
import org.skypro.skyshop.product.*;

import java.util.*;

public class ProductBasket {

    private Map<String, List<Product>> products = new HashMap<>();

    public void addProductIntoTheBasket(Product product) {
        List<Product> listForThisProduct = products.computeIfAbsent(product.getProductName(), k -> new ArrayList<>());
        listForThisProduct.add(product);
    }

    public int calculateTotalAmount() {
        int totalSum = 0;
        for (List<Product> productList : products.values()) {
            for (Product p : productList) {
                totalSum += p.getPrice();
            }
        }
        return totalSum;
    }

    public int specialProductsCount() {
        int totalSpecialCount = 0;
        for (List<Product> productList : products.values()) {
            for (Product p : productList) {
                if (p.isSpecial()) {
                    totalSpecialCount++;
                }
            }
        }
        return totalSpecialCount;
    }


    public void printTheBasket() {
        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
        } else {
            for (List<Product> productList : products.values()) {
                for (Product p : productList) {
                    System.out.println(p);
                }
            }
            System.out.println("Итого: <" + calculateTotalAmount() + ">");
            System.out.println("Специальных товаров: <" + specialProductsCount() + ">");
        }
    }

    public List<Product> deleteFromBasket(String name) {
        List<Product> deletedProducts = new ArrayList<>();
        List<Product> productsToRemove = products.getOrDefault(name, new ArrayList<>());
        deletedProducts.addAll(productsToRemove);
        products.remove(name);
        return deletedProducts;
    }
}