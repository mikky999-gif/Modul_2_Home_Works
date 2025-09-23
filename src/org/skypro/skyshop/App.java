package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.Product;

public class App {
     public static void main(String[] args) {

         Product prod1 = new Product("рыба", 1000);
         Product prod2 = new Product("мясо", 800);
         Product prod3 = new Product("яйца", 200);
         Product prod4 = new Product("конфеты", 500);

         ProductBasket productBasket = new ProductBasket();
         productBasket.addProductIntoTheBasket(prod1);
         productBasket.addProductIntoTheBasket(prod2);
         productBasket.addProductIntoTheBasket(prod3);
      // productBasket.addProductIntoTheBasket(prod4);
         productBasket.printTheBasket();
         productBasket.calculateTotalAmount();
         productBasket.findProductInTheBasket("конфеты");
         productBasket.findProductInTheBasket("рыба");
         productBasket.clearBasket();
         productBasket.printTheBasket();
         productBasket.calculateTotalAmount();
         productBasket.findProductInTheBasket("конфеты");
         productBasket.findProductInTheBasket("рыба");
     }
}