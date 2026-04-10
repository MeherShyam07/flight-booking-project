package com.flight_booking_Project;

import java.util.Scanner;

public class ShoppingCart {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);

        int choice = 0;
        int total = 0;
        int count = 0;

        while (choice != 3) {

            System.out.println("1. Add item");
            System.out.println("2. View total");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                if (count >= 5) {
                    System.out.println("You can add only 5 items");
                    continue;
                }

                System.out.print("Enter item name: ");
                String name = sc.nextLine();

                System.out.print("Enter item price: ");
                int price = sc.nextInt();

                total = total + price;
                count++;

                System.out.println(name + " added. Current total: " + total);
            }

            else if (choice == 2) {

                double discount = total * 0.08;
                double finalAmount = total - discount;

                System.out.println("Total amount: " + total);
                System.out.println("Discount (8%): " + discount);
                System.out.println("Final amount: " + finalAmount);
            }

            else if (choice == 3) {
                System.out.println("Exit Thank you...!!");
            }

            else {
                System.out.println("Invalid choice");
            }
        }

        sc.close();
  
		    }
		
	}