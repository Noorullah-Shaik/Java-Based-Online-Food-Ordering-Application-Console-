package main;

public class Billing {
 public static void generateBill(double bill) {
	    System.out.println("Your bill :" + bill);
	    double gst = bill * 0.15;
	    System.out.printf("GST Tax : %.2f\n", gst);
	    double dc = bill * 0.09;
	    System.out.printf("Delivery Charges : %.2f\n", dc);
	    double discount = bill * 0.05;
	    System.out.printf("Discount on order : %.2f\n", discount);
	    System.out.printf("Total Amount : %.2f\n", (bill + gst + dc - discount));
    }
}
