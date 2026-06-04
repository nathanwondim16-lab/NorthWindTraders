package com.pluralsight.ui;

import com.pluralsight.dao.*;
import java.util.Scanner;

public class HomeScreen {
    private static final Scanner scanner = new Scanner(System.in);

    private final ProductDao productDao = new ProductDao();
    private final CustomerDao customerDao = new CustomerDao();


    public void start() {
        while(true) {
            System.out.print("""
                What do you want to do?
                
                 1) Display all products
                 2) Display all customers
                
                 0) Exit
                
                Select Option ->\s""");

            int option = Integer.parseInt(scanner.next().strip());
            scanner.nextLine();

            switch(option) {
                case 1 -> productDao.displayAllProducts();
                case 2 -> customerDao.displayAllCustomers();

                case 0 -> {
                    System.out.println("\nSee you next time 👋🏾");
                    System.exit(0);
                }

                default -> System.out.println("\nINVALID OPTION SELECTED. PLEASE TRY AGAIN\n");
            }
        }
    }
}