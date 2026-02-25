package com.test3;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test65 {

    public static void main(String[] args) {

//        Write a Java method to process a list of orders and group
//        them by customer ID,
//        returning a Map<Long, List<Order>>.
//        Avoid using any libraries beyond standard Java.

      //  List<Order> orders = new ArrayList<>();
       // orders.parallelStream().collect(Collectors.groupingBy(Customer::getId(),Collectors))


      //  Write a Java method to process a list of orders and group them by customer ID, returning a Map<Long, List<Order>>. Avoid using any libraries beyond standard Java.




      List<Order> orders = createSampleOrders();
      Map<Long, List<Order>> orderMap = groupOrdersByCustomerWithComputeIfAbsent(orders);
       orderMap.forEach((k, v) -> {
           System.out.println("==========WithComputeIfAbsent=========Customer Id: "+k);
           System.out.println("==========WithComputeIfAbsent=========Oders "+v.size());

       });

        System.out.println("=======================================");

        System.out.println("=======================================");


        Map<Long, List<Order>> orderMap1 = groupOrdersByCustomerWithoutComputeIfPresent(orders);
        orderMap1.forEach((k, v) -> {
            System.out.println("==========WithComputeIfPresent=========Customer Id: "+k);
            System.out.println("==========WithComputeIfPresent=========Orders "+v.size());

        });

        System.out.println("==========Using===Stream===========================");

        // Using Stream

        Map<Long,List<Order>> map = orders.stream()
                .collect(Collectors.groupingBy(Order::getCustomerId));
        map.forEach((k, v) -> {
            System.out.println("==========Stream=========Customer Id: "+k);
            System.out.println("==========Stream=========Orders "+v.size());
        });

    }


    public static List<Order> createSampleOrders() {
        List<Order> orders = new ArrayList<>();

        // Customer 1 orders
        orders.add(new Order(1L, 1L, "Laptop", 999.99, LocalDate.of(2023, 10, 1)));
        orders.add(new Order(2L, 1L, "Mouse", 25.50, LocalDate.of(2023, 10, 2)));
        orders.add(new Order(3L, 1L, "Keyboard", 75.00, LocalDate.of(2023, 10, 3)));

        // Customer 2 orders
        orders.add(new Order(4L, 2L, "Phone", 699.99, LocalDate.of(2023, 10, 1)));
        orders.add(new Order(5L, 2L, "Headphones", 150.00, LocalDate.of(2023, 10, 5)));

        // Customer 3 orders
        orders.add(new Order(6L, 3L, "Tablet", 299.99, LocalDate.of(2023, 10, 4)));
        orders.add(new Order(7L, 3L, "Case", 19.99, LocalDate.of(2023, 10, 6)));
        orders.add(new Order(8L, 3L, "Charger", 29.99, LocalDate.of(2023, 10, 7)));

        // Customer 4 with single order
        orders.add(new Order(9L, 4L, "Book", 15.99, LocalDate.of(2023, 10, 8)));

        return orders;
    }

    // --------------------------------------------------------------
    // 1. Using computeIfAbsent (Recommended & Clean) - Java 8+
    // --------------------------------------------------------------
    public static Map<Long, List<Order>> groupOrdersByCustomerWithComputeIfAbsent(List<Order> orders) {

        Map<Long, List<Order>> map = new HashMap<>();
         for (Order order : orders) {

             map.computeIfAbsent(order.getCustomerId(), id -> new ArrayList<>()).add(order);

         }


       return map;
    }

    // --------------------------------------------------------------
    // 2. Using computeIfPresent + manual put (Less common for this case)
    // --------------------------------------------------------------

    public  static Map<Long, List<Order>> groupOrdersByCustomerWithoutComputeIfPresent(List<Order> orders) {
        Map<Long, List<Order>> map = new HashMap<>();
        for (Order order : orders) {

            // If the key was NOT present → create new list and put it
            map.putIfAbsent(order.getCustomerId(), new ArrayList<>());

            // If the key already exists → just add the order to existing list
            map.computeIfPresent(order.getCustomerId(), (id,existingList)->{
                      existingList.add(order);
                      return existingList;
                    });

        }
        return map;
    }
}
