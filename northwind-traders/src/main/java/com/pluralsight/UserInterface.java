package com.pluralsight;

import com.pluralsight.models.product;
import java.util.List;

public class UserInterface {
    public void start() {

        productDOA productDAO = new productDOA();

        try {
            List<product> myProducts = productDAO.getProducts();

            System.out.printf("%-5s %-35s %-10s %-10s%n",
                    "ID", "Name", "Price", "Stock");

            System.out.println("---------------------------------------------------------------");

            for (product p : myProducts) {

                System.out.printf("%-5d %-35s %-10.2f %-10d%n",
                        p.getId(),
                        p.getProductName(),
                        p.getUnitePrice(),
                        p.getUnitsInStock());
            }

        } catch (Exception e) {
            System.out.println("There was an error: " + e.getMessage());
        }
    }
}
