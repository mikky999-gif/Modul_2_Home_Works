package org.skypro.skyshop;

import org.skypro.skyshop.base.Article;
import org.skypro.skyshop.base.SearchEngine;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;

import java.util.Arrays;

public class App {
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
         SearchEngine searchEngine = new SearchEngine(5);
         searchEngine.add(simpleProduct);
         searchEngine.add(fixPriceProduct);
         searchEngine.add(discountedProduct);
         Article articleOrange = new Article("Лимон содержит много витамина С.", "Лимон");
         Article articleMeet = new Article("Рыбу необходимо употреблять в пищу ежедневно.", "Рыба");
         searchEngine.add(articleOrange);
         searchEngine.add(articleMeet);
         Searchable[] results1 = searchEngine.search("Лимон");
         for (Searchable s : results1) {
             if (s != null) {
                 System.out.println(s.getStringRepresentation());
             }
         }
         /*Searchable[] results2 = searchEngine.search("Мясо");
         for (Searchable s : results2) {
             if (s != null) {
                 System.out.println(s.getStringRepresentation());
             }
         }
         Searchable[] results3 = searchEngine.search("Колбаса");
         for (Searchable s : results3) {
             if (s != null) {
                 System.out.println(s.getStringRepresentation());
             }
         }*/
     }
}