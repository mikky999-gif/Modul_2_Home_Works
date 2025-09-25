package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;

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
     }
}