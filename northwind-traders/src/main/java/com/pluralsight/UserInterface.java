package com.pluralsight;

import com.pluralsight.models.product;
import com.pluralsight.models.Customer;

import java.util.List;
import java.util.Scanner;

public class UserInterface {

    Scanner scanner = new Scanner(System.in);

    ProductDAO productDAO = new ProductDAO();
    CustomerDAO customerDAO = new CustomerDAO();

    public void start() {

        boolean running = true;

        while (running) {

            System.out.println("\nWhat do you want to do?");
            System.out.println("1) Display all products");
            System.out.println("2) Display all customers");
            System.out.println("0) Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    displayProducts();
                    break;

                case "2":
                    displayCustomers();
                    break;

                case "0":
                    System.out.println("Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void displayProducts() {

        try {
            List<product> products = productDAO.getProducts();

            System.out.printf("%-5s %-35s %-10s %-10s%n",
                    "ID", "Name", "Price", "Stock");

            System.out.println("---------------------------------------------------------------");

            for (product p : products) {

                System.out.printf("%-5d %-35s %-10.2f %-10d%n",
                        p.getId(),
                        p.getProductName(),
                        p.getUnitePrice(),
                        p.getUnitsInStock());
            }

        } catch (Exception e) {
            System.out.println("Error retrieving products: " + e.getMessage());
        }
    }

    private void displayCustomers() {

        try {
            List<Customer> customers = customerDAO.getCustomers();

            System.out.printf("%-25s %-40s %-20s %-20s %-20s%n",
                    "Contact Name", "Company Name", "City", "Country", "Phone");

            System.out.println("-----------------------------------------------------------------------------------------------------------------------------");

            for (Customer c : customers) {

                System.out.printf("%-25s %-40s %-20s %-20s %-20s%n",
                        c.getContactName(),
                        c.getCompanyName(),
                        c.getCity(),
                        c.getCountry(),
                        c.getPhone());
            }

        } catch (Exception e) {
            System.out.println("Error retrieving customers: " + e.getMessage());
        }
    }
}