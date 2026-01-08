package main;

public class OtpService {
    public static boolean verifyOtpFlow() {
        int a = (int)(Math.random() * (9999 - 1001 + 1) + 1001);
        System.out.println("OTP sent to your registered mobile number");
        try {
            Thread.sleep(3000);
            System.out.println("your OTP: " + a);
        } catch (InterruptedException e) {
            System.out.println("Error in OTP generation.");
        }
        System.out.println("Enter your OTP: ");
        int b = Restaurant.sc.nextInt();
        return b == a;
    }
}