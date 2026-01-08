package main;


public class BawarchiRestaurant extends Restaurant {

    // Chinese Veg Cuisine
    private double CP(int q) { return q * 200; }     // Chilly Paneer
    private double P65(int q) { return q * 200; }    // Paneer 65
    private double VM(int q) { return q * 180; }     // Vegetable Manchuria
    private double GM(int q) { return q * 180; }     // Gobi Manchuria
    private double G65(int q) { return q * 180; }    // Gobi 65

    // Rice & Noodles
    private double CN(int q) { return q * 180; }     // Chicken Noodles
    private double CFR(int q) { return q * 180; }    // Chicken Fried Rice
    private double ZR(int q) { return q * 150; }     // Zeera Rice
    private double EN(int q) { return q * 150; }     // Egg Noodles
    private double VN(int q) { return q * 150; }     // Veg Noodles
    private double CR(int q) { return q * 150; }     // Curd Rice

    // Hyderabad Biryani
    private double MBF(int q) { return q * 300; }    // Mutton Biryani Full
    private double CBF(int q) { return q * 270; }    // Chicken Biryani
    private double FB(int q) { return q * 270; }     // Fish Biryani
    private double EB(int q) { return q * 150; }     // Egg Biryani
    private double VB(int q) { return q * 150; }     // Veg Biryani

    // Roti & Naan
    private double BN(int q) { return q * 30; }      // Butter Naan
    private double PN(int q) { return q * 25; }      // Plain Naan
    private double TR(int q) { return q * 20; }      // Tandoor Roti
    private double RR(int q) { return q * 20; }      // Rumali Roti

    // Chicken Curries
    private double BC(int q) { return q * 270; }     // Butter Chicken
    private double KC(int q) { return q * 270; }     // Kadai Chicken
    private double HC(int q) { return q * 270; }     // Hyderabadi Chicken
    private double BSC(int q) { return q * 300; }    // Bawarchi Spl Chicken Curry

    // Mutton Curries
    private double KMC(int q) { return q * 270; }    // Kheema Masala Curry
    private double MMC(int q) { return q * 300; }    // Mutton Masala Curry
    private double MMB(int q) { return q * 300; }    // Methi Mutton With Bone
    private double BSMC(int q) { return q * 300; }   // Bawarchi Special Mutton Curry

    // Desserts
    private double RS(int q) { return q * 80; }      // Rasmalai
    private double GJ(int q) { return q * 80; }      // Gulab Jamun
    private double DKM(int q) { return q * 80; }     // Double Ka Meetha
    private double GKH(int q) { return q * 80; }     // Gajar Ka Halwa
    private double KKK(int q) { return q * 80; }     // Kadhu Ka Kheer

    // Beverages
    private double DC(int q) { return q * 25; }      // Diet Coke
    private double TU(int q) { return q * 25; }      // Thums Up
    private double PP(int q) { return q * 25; }      // Pepsi
    @Override
    public void menu() {
//        MenuPrinter.printBawarchiLogo();
//        MenuPrinter.printMenuBox("BAWARCHI MENU");
    	System.out.println("Welcome To Bawarchi Restaurant");
        System.out.println("Press \n1 for STARTERS\n2 for BIRYANI\n3 for NOODLES\n4 for SEA FOOD\n5 for BEVERAGES");
        System.out.println("Press \n1 for Chinese Veg Cuisine\n2 for Rice & Noodles\n3 for Hyderabad Biryani\n4 for Roti & Naan\n5 for Chicken Curries\n6 for Mutton Curries\n7 for Dessert\n8 for Beverages");

        int n = safeNextInt();

        if (n == 1) {
            System.out.println("1. Chilly Paneer - RS.200\n2. Paneer 65 - RS.200\n3. Vegetable Manchuria - RS.180\n4. Gobi Manchuria - RS.180\n5. Gobi 65 - RS.180");
            int s = safeNextInt();
            System.out.println("Enter your quantity");
            if (s == 1) bill += CP(safeNextInt());
            else if (s == 2) bill += P65(safeNextInt());
            else if (s == 3) bill += VM(safeNextInt());
            else if (s == 4) bill += GM(safeNextInt());
            else if (s == 5) bill += G65(safeNextInt());
            else invalidInputAndRepeat();

        } else if (n == 2) {
            System.out.println("1. Chicken Noodles - RS.180\n2. Chicken Fried Rice - RS.180\n3. Zeera Rice - RS.150\n4. Egg Noodles - RS.150\n5. Veg Noodles - RS.150\n6. Curd Rice - RS.150");
            int s = safeNextInt();
            System.out.println("Enter your quantity");
            if (s == 1) bill += CN(safeNextInt());
            else if (s == 2) bill += CFR(safeNextInt());
            else if (s == 3) bill += ZR(safeNextInt());
            else if (s == 4) bill += EN(safeNextInt());
            else if (s == 5) bill += VN(safeNextInt());
            else if (s == 6) bill += CR(safeNextInt());
            else invalidInputAndRepeat();

        } else if (n == 3) {
            System.out.println("1. Mutton Biryani Full - RS.300\n2. Chicken Biryani - RS.270\n3. Fish Biryani - RS.270\n4. Egg Biryani - RS.150\n5. Veg Biryani - RS.150");
            int s = safeNextInt();
            System.out.println("Enter your quantity");
            if (s == 1) bill += MBF(safeNextInt());
            else if (s == 2) bill += CBF(safeNextInt());
            else if (s == 3) bill += FB(safeNextInt());
            else if (s == 4) bill += EB(safeNextInt());
            else if (s == 5) bill += VB(safeNextInt());
            else invalidInputAndRepeat();

        } else if (n == 4) {
            System.out.println("1. Butter Naan - RS.30\n2. Plain Naan - RS.25\n3. Tandoor Roti - RS.20\n4. Rumali Roti - RS.20");
            int s = safeNextInt();
            System.out.println("Enter your quantity");
            if (s == 1) bill += BN(safeNextInt());
            else if (s == 2) bill += PN(safeNextInt());
            else if (s == 3) bill += TR(safeNextInt());
            else if (s == 4) bill += RR(safeNextInt());
            else invalidInputAndRepeat();

        } else if (n == 5) {
            System.out.println("1. Butter Chicken - RS.270\n2. Kadai Chicken - RS.270\n3. Hyderabadi Chicken - RS.270\n4. Bawarchi Spl Chicken Curry - RS.300");
            int s = safeNextInt();
            System.out.println("Enter your quantity");
            if (s == 1) bill += BC(safeNextInt());
            else if (s == 2) bill += KC(safeNextInt());
            else if (s == 3) bill += HC(safeNextInt());
            else if (s == 4) bill += BSC(safeNextInt());
            else invalidInputAndRepeat();

        } else if (n == 6) {
            System.out.println("1. Kheema Masala Curry - RS.270\n2. Mutton Masala Curry - RS.300\n3. Methi Mutton With Bone - RS.300\n4. Bawarchi Special Mutton Curry - RS.300");
            int s = safeNextInt();
            System.out.println("Enter your quantity");
            if (s == 1) bill += KMC(safeNextInt());
            else if (s == 2) bill += MMC(safeNextInt());
            else if (s == 3) bill += MMB(safeNextInt());
            else if (s == 4) bill += BSMC(safeNextInt());
            else invalidInputAndRepeat();

        } else if (n == 7) {
            System.out.println("1. Rasmalai - RS.80\n2. Gulab Jamun - RS.80\n3. Double Ka Meetha - RS.80\n4. Gajar Ka Halwa - RS.80\n5. Kadhu Ka Kheer - RS.80");
            int s = safeNextInt();
            System.out.println("Enter your quantity");
            if (s == 1) bill += RS(safeNextInt());
            else if (s == 2) bill += GJ(safeNextInt());
            else if (s == 3) bill += DKM(safeNextInt());
            else if (s == 4) bill += GKH(safeNextInt());
            else if (s == 5) bill += KKK(safeNextInt());
            else invalidInputAndRepeat();

        } else if (n == 8) {
            System.out.println("1. Diet Coke - RS.25\n2. Thums Up - RS.25\n3. Pepsi - RS.25");
            int s = safeNextInt();
            System.out.println("Enter your quantity");
            if (s == 1) bill += DC(safeNextInt());
            else if (s == 2) bill += TU(safeNextInt());
            else if (s == 3) bill += PP(safeNextInt());
            else invalidInputAndRepeat();

        } else {
            invalidInputAndRepeat();
            return;
        }

        // After selection, go to post menu flow
        postMenuFlow();
    }
}