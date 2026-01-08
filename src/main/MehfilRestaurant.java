package main;

public class MehfilRestaurant extends Restaurant {

    // --- STARTERS ---
    private double CC(int q) { return q * 260; }     // Chilli Chicken
    private double C65(int q) { return q * 260; }    // Chicken 65
    private double CD(int q) { return q * 270; }     // Chicken Drumsticks
    private double CM(int q) { return q * 270; }     // Chicken Majestic
    private double TC(int q) { return q * 240; }     // Tandoori Chicken

    // --- BIRYANI ---
    private double CBS(int q) { return q * 150; }    // Chicken Biryani Single
    private double CBF(int q) { return q * 250; }    // Chicken Biryani Full
    private double SCB(int q) { return q * 330; }    // Special Chicken Biryani
    private double CBFA(int q) { return q * 600; }   // Chicken Biryani Family
    private double MBS(int q) { return q * 170; }    // Mutton Biryani Single
    private double MBF(int q) { return q * 280; }    // Mutton Biryani Full
    private double SMB(int q) { return q * 370; }    // Special Mutton Biryani
    private double PB(int q) { return q * 230; }     // Paneer Biryani
    private double VFR(int q) { return q * 150; }    // Veg Fried Rice
    private double VBFA(int q) { return q * 450; }   // Veg Biryani Family

    // --- NOODLES ---
    private double VN(int q) { return q * 100; }     // Veg Noodles
    private double EN(int q) { return q * 120; }     // Egg Noodles
    private double CN(int q) { return q * 150; }     // Chicken Noodles

    // --- SEA FOOD ---
    private double AF(int q) { return q * 180; }     // Apollo Fish
    private double CFDW(int q) { return q * 180; }   // Chilly Fish Dry/Wet
    private double CPDW(int q) { return q * 180; }   // Chilly Prawns Dry/Wet
    private double LP(int q) { return q * 190; }     // Loose Prawns

    // --- BEVERAGES ---
    private double DC(int q) { return q * 25; }      // Diet Coke
    private double TU(int q) { return q * 25; }      // Thums Up
    private double PP(int q) { return q * 25; }      // Pepsi
    
    @Override
    public void menu() {
        //MenuPrinter.printMehfilLogo();
        //MenuPrinter.printMenuBox("MEHFIL MENU");
    	System.out.println("Welcome To Mehfil Restaurant");
        System.out.println("Press \n1 for STARTERS\n2 for BIRYANI\n3 for NOODLES\n4 for SEA FOOD\n5 for BEVERAGES");

        int n = safeNextInt();

        if (n == 1) {
            System.out.println("1. Chilli Chicken - RS.260\n2. Chicken 65 - RS.260\n3. Chicken Drumsticks - RS.270\n4. Chicken Majestic - RS.270\n5. Tandoori Chicken - RS.240");
            int s = safeNextInt();
            System.out.println("Enter your quantity");
            if (s == 1) bill += CC(safeNextInt());
            else if (s == 2) bill += C65(safeNextInt());
            else if (s == 3) bill += CD(safeNextInt());
            else if (s == 4) bill += CM(safeNextInt());
            else if (s == 5) bill += TC(safeNextInt());
            else invalidInputAndRepeat();

        } else if (n == 2) {
            System.out.println("1. Chicken Biryani Single - RS.150\n2. Chicken Biryani Full - RS.250\n3. Special Chicken Biryani - RS.330\n4. Chicken Biryani Family - RS.600\n5. Mutton Biryani Single - RS.170\n6. Mutton Biryani Full - RS.280\n7. Special Mutton Biryani - RS.370\n8. Paneer Biryani - RS.230\n9. Veg Fried Rice - RS.150\n10. Veg Biryani Family - RS.450");
            int s = safeNextInt();
            System.out.println("Enter your quantity");
            if (s == 1) bill += CBS(safeNextInt());
            else if (s == 2) bill += CBF(safeNextInt());
            else if (s == 3) bill += SCB(safeNextInt());
            else if (s == 4) bill += CBFA(safeNextInt());
            else if (s == 5) bill += MBS(safeNextInt());
            else if (s == 6) bill += MBF(safeNextInt());
            else if (s == 7) bill += SMB(safeNextInt());
            else if (s == 8) bill += PB(safeNextInt());
            else if (s == 9) bill += VFR(safeNextInt());
            else if (s == 10) bill += VBFA(safeNextInt());
            else invalidInputAndRepeat();

        } else if (n == 3) {
            System.out.println("1. Veg Noodles - RS.100\n2. Egg Noodles - RS.120\n3. Chicken Noodles - RS.150");
            int s = safeNextInt();
            System.out.println("Enter your quantity");
            if (s == 1) bill += VN(safeNextInt());
            else if (s == 2) bill += EN(safeNextInt());
            else if (s == 3) bill += CN(safeNextInt());
            else invalidInputAndRepeat();

        } else if (n == 4) {
            System.out.println("1. Apollo Fish - RS.180\n2. Chilly Fish Dry/Wet - RS.180\n3. Chilly Prawns Dry/Wet - RS.180\n4. Loose Prawns - RS.190");
            int s = safeNextInt();
            System.out.println("Enter your quantity");
            if (s == 1) bill += AF(safeNextInt());
            else if (s == 2) bill += CFDW(safeNextInt());
            else if (s == 3) bill += CPDW(safeNextInt());
            else if (s == 4) bill += LP(safeNextInt());
            else invalidInputAndRepeat();

        } else if (n == 5) {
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
