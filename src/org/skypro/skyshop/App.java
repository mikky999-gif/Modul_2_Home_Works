package org.skypro.skyshop;

import org.skypro.skyshop.base.Article;
import org.skypro.skyshop.base.SearchEngine;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.SortedSet;


public class App {
    private static List<Product> deletedProducts;

    public static void main(String[] args) {

         SimpleProduct simpleProduct = new SimpleProduct("Апельсин", 80);
         System.out.println(simpleProduct.getProductName());
         System.out.println(simpleProduct.getPrice());

         DiscountedProduct discountedProduct = new DiscountedProduct("Мясо", 100, 10);
         System.out.println(discountedProduct.getProductName());
         System.out.println(discountedProduct.getPrice());

         FixPriceProduct fixPriceProduct = new FixPriceProduct("Колбаса");
         System.out.println(fixPriceProduct.getProductName());
         System.out.println(fixPriceProduct.getPrice());

         ProductBasket productBasket = new ProductBasket();
         productBasket.addProductIntoTheBasket(simpleProduct);
         productBasket.addProductIntoTheBasket(discountedProduct);
         productBasket.addProductIntoTheBasket(fixPriceProduct);

         productBasket.printTheBasket();

         System.out.println();
         /*SearchEngine searchEngine = new SearchEngine(10);
         searchEngine.add(simpleProduct);
         searchEngine.add(fixPriceProduct);
         searchEngine.add(discountedProduct);
         Article articleOrange = new Article("Лимон содержит много витамина С.", "Лимон");
         Article articleMeet = new Article("Рыбу необходимо употреблять в пищу ежедневно.", "Рыба");
         searchEngine.add(articleOrange);
         searchEngine.add(articleMeet);
         Searchable[] results = searchEngine.search("Апельсин");
         for (Searchable s : results) {
             if (s != null) {
                 System.out.println(s.getStringRepresentation());
             }
         }*/
         System.out.println();
         System.out.println("Исключения в Java");
         System.out.println();
         SimpleProduct simpleProductNew = new SimpleProduct("Сосиски", 10);
         System.out.println(simpleProductNew);
         DiscountedProduct discountedProductNew = new DiscountedProduct("Конфеты", 100, 10);
         System.out.println(discountedProductNew);
         System.out.println();
         System.out.println("Обработка исключений:");
         try {
             SimpleProduct zeroPriceProduct = new SimpleProduct("Хлеб", 0);
         } catch(IllegalArgumentException ex) {
             System.err.println(ex.getMessage());
         }
         try {
             DiscountedProduct invalidDiscountProduct = new DiscountedProduct("Газировка", -50, 150);
         } catch(IllegalArgumentException ex) {
             System.err.println(ex.getMessage());
         }
         try {
             DiscountedProduct validDiscountProduct = new DiscountedProduct("Молоко", 60, 10);
             System.out.println(validDiscountProduct);
         } catch(IllegalArgumentException ex) {
             System.err.println(ex.getMessage());
         }
         System.out.println();
         /*System.out.println("Поиск наилучшего соответствия:");
         searchEngine.add(new Article("Статья А", "hellopkjmkllhellolkll;;'';kkhellollllkjkhello"));
         searchEngine.add(new Article("Статья B", "hellojklkkhellol;'lp[;'olphellokjhkj"));
         searchEngine.add(new Article("Статья C", "hello"));
         try {
             Searchable bestMatch = searchEngine.findBestMatch(" ");
             System.out.println("Лучший результат: " + bestMatch.getObjectName());
         } catch (BestResultNotFound e) {
             System.err.println(e.getMessage());
         }
         System.out.println();*/
         System.out.println("Тема Framework: List");
         productBasket.deleteFromBasket("Мясо");
         productBasket.deleteFromBasket("orange");
         System.out.println();
         productBasket.printTheBasket();
         System.out.println();
         deletedProducts = productBasket.deleteFromBasket("orange");
         if (deletedProducts.isEmpty()) {
             System.out.println("Список пуст.");
         } else {
             System.out.println("Удалённые продукты:");
             deletedProducts.forEach(System.out::println);
         }
         System.out.println();
         System.out.println("Финальное содержимое корзины:");
         productBasket.printTheBasket();
         System.out.println();
         /*System.out.println("Демонстрация SearchEngine:");
        try {
            Searchable bestMatch = searchEngine.findBestMatch("hello");
            System.out.println("Лучший результат: " + bestMatch.getObjectName());
        } catch (BestResultNotFound e) {
            System.err.println(e.getMessage());
        }
        try {
            Searchable bestMatch = searchEngine.findBestMatch("uy");
            System.out.println("Лучший результат: " + bestMatch.getObjectName());
        } catch (BestResultNotFound e) {
            System.err.println(e.getMessage());
        }
        try {
            Searchable bestMatch = searchEngine.findBestMatch("  ");
            System.out.println("Лучший результат: " + bestMatch.getObjectName());
        } catch (BestResultNotFound e) {
            System.err.println(e.getMessage());
        }*/
        System.out.println();
        System.out.println("Тема Framework: Map");
        productBasket.printTheBasket();
        System.out.println();System.out.println("Поиск наилучшего соответствия:");
        SearchEngine searchEngine = new SearchEngine(10);
        searchEngine.add(new Article("Статья А", "hellopkjmkllhellolkll;;'';kkhellollllkjkhello"));
        searchEngine.add(new Article("Статья B", "hellojklkkhellol;'lp[;'olphellokjhkj"));
        searchEngine.add(new Article("Статья C", "hello"));
        /*Map<String, Searchable> results = searchEngine.search("hello");

        if (!results.isEmpty()) {
            System.out.println("Найденные результаты:");
            for (Map.Entry<String, Searchable> entry : results.entrySet()) {
                System.out.println(entry.getValue().getStringRepresentation());
            }
        } else {
            System.out.println("Совпадений не найдено.");
        }*/
        System.out.println();
        System.out.println("Тема Framework: Set");
        SearchEngine engine = new SearchEngine(10);
        engine.add(new Article("История", "Изучение истории начинается в 7 классе"));
        engine.add(new Article("Математика","В 7 классе математика делится на алгебру, геометрию и ТВИС"));
        SortedSet<Searchable> results = engine.search("класс");
        results.forEach(System.out::println);
        System.out.println();
        System.out.println();
     }
}