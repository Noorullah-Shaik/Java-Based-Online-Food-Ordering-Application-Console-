package main;

public class Swiggy {
    private String userName = "CVCORP";
    private String password = "CVCORP123";
    private String phNo = "9999956789";

    public void signup() {
        System.out.println("Enter Username: ");
        userName = Restaurant.sc.next();
        System.out.println("Enter Password: ");
        password = Restaurant.sc.next();
        System.out.println("Enter Mobile Number: ");
        phNo = Restaurant.sc.next();
        if (OtpService.verifyOtpFlow()) {
            System.out.println("Signup Successful!");
            login();
        }
    }

    public void login() {
    	System.out.println("Enter your Details for LOGIN...");
        System.out.println("Enter Username: ");
        String u = Restaurant.sc.next();
        System.out.println("Enter Password: ");
        String p = Restaurant.sc.next();
        System.out.println("Enter Mobile Number: ");
        String phone = Restaurant.sc.next();

        if (u.equals(userName) && p.equals(password) && phone.equals(phNo)) {
            new Restaurants().start();
        } else {
            System.out.println("Invalid credentials or phone number!");
        }
    }

    public void forgot() {
        System.out.println("Enter your registered mobile number: ");
        String phone = Restaurant.sc.next();
        if (phone.equals(phNo)) {
            if (OtpService.verifyOtpFlow()) {
                System.out.println("Your account details:");
                System.out.println("Username: " + userName);
                System.out.println("Password: " + password);
            }
        } else {
            System.out.println("Phone number mismatch!");
        }
    }
}