package main;

public class Restaurants {
    public void start() {
        System.out.println("From Which RESTAURANT do you want to order??");
        System.out.println("1. Mehfil Restaurant\n2. Paradise Restaurant\n3. Bawarchi Restaurant");
        int n = Restaurant.sc.nextInt();

        if (n == 1) new MehfilRestaurant().menu();
        else if (n == 2) new ParadiseRestaurant().menu();
        else if (n == 3) new BawarchiRestaurant().menu();
        else {
            System.out.println("Invalid Input!! Please try again...");
            start();
        }
    }
}