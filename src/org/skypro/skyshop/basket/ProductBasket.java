package org.skypro.skyshop.basket;
import org.skypro.skyshop.product.Product;

import java.util.*;

public class ProductBasket {

    private Map<String, List<Product>> products = new HashMap<>();

    public void addProductIntoTheBasket(Product product) {
        List<Product> listForThisProduct = products.computeIfAbsent(product.getProductName(), k -> new ArrayList<>());
        listForThisProduct.add(product);
    }

    public int calculateTotalAmount() {
        return products.values().stream()
                .flatMap(Collection::stream)
                .mapToInt(Product::getPrice)
                .sum();
    }

    private long getSpecialCount() {
        return products.values().stream()
                .flatMap(Collection::stream)
                .filter(Product::isSpecial)
                .count();
    }

    public int specialProductsCount() {
        return Math.toIntExact(getSpecialCount());
    }

    public void printTheBasket() {
        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
        } else {
            products.values().stream()
                    .flatMap(Collection::stream)
                    .forEach(System.out::println);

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