package main;

import java.util.Scanner;

import java.util.InputMismatchException;

public abstract class Restaurant {
    protected static final Scanner sc = new Scanner(System.in);
    protected double bill = 0;

    public abstract void menu();

    protected void invalidInputAndRepeat() {
        System.out.println("Invalid Input!! Please enter valid option...");
        menu();
    }

    protected int safeNextInt() {
        try {
            return sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input type! Please enter a number.");
            sc.nextLine(); // clear bad input
            return safeNextInt(); // retry
        }
    }

    public void postMenuFlow() {
        System.out.println("Press\n1. another selection\n2. billing\nAny other number to exit");
        int opt = safeNextInt();
        if (opt == 1) menu();
        else if (opt == 2) {
            if (bill > 0) Billing.generateBill(bill);
            else System.out.println("No orders selected");
        } else {
            System.out.println("Thank you! Visit again...");
        }
    }
}