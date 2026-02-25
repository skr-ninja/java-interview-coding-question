package com.interview.stream.ecom;

import com.test.TestSingleton;

import java.util.ArrayList;
import java.util.List;

public class EcomMain {

    public static void main(String[] args) {

        Product product1 = new Product();
        product1.productId = 1;
        product1.price = 400;

        Product product2 = new Product();
        product2.productId = 2;
        product2.price = 500;

        Product product3 = new Product();
        product3.productId = 3;
        product3.price = 1000;

        Product product4 = new Product();
        product4.productId = 4;
        product4.price = 150;

        List<Product> productsList1 = List.of(product1, product2);
        List<Product> products2 = List.of(product3, product4);


        List<Order> list = List.of(
                new Order(1, productsList1),
                new Order(2, products2)

        );

        // getting order behalf of product Id
          list.stream()
                  .filter(order -> order.orderId == 2)
                  .forEach(System.out::println);

          // get order price grater than 500

        list.stream().filter(order -> order.products.stream()
                .anyMatch(product -> product.price>500)).forEach(System.out::println);

    }
}
