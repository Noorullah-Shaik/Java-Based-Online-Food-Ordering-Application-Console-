package main;

public class MainApp {
    public static void main(String[] args) {
        while (true) {
            System.out.println("Select an option:");
            System.out.println("1. Zomato (Signup/Login -> Order)");
            System.out.println("2. Swiggy (Signup/Login -> Order)");
            System.out.println("3. Direct Restaurants (skip signup/login)");
            System.out.println("4. Exit");
            int choice = Restaurant.sc.nextInt();

            switch (choice) {
                case 1:
                    new Zomato().signup();
                    break;
                case 2:
                    new Swiggy().signup();
                    break;
                case 3:
                    new Restaurants().start();
                    break;
                case 4:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
            System.out.println("----------------------------------------------------------------------------------------------------------------------------------------");
        }
    }
}