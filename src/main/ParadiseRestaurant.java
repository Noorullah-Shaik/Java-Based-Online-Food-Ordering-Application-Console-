package main;

public class ParadiseRestaurant extends Restaurant {

    // --- BIRYANIS ---
    private double CB(int q) { return q * 210; }     // Chicken Biryani
    private double MB(int q) { return q * 250; }     // Mutton Biryani
    private double CBFP(int q) { return q * 530; }   // Chicken Family Pack
    private double MBFP(int q) { return q * 570; }   // Mutton Family Pack
    private double SCB(int q) { return q * 330; }    // Special Chicken Biryani
    private double SMB(int q) { return q * 370; }    // Special Mutton Biryani
    private double VB(int q) { return q * 200; }     // Veg Biryani
    private double VBFP(int q) { return q * 380; }   // Veg Family Pack
    private double VBSP(int q) { return q * 570; }   // Veg Supreme Pack

    // --- STARTERS ---
    private double CC(int q) { return q * 260; }     // Chilli Chicken
    private double C65(int q) { return q * 250; }    // Chicken 65
    private double PC(int q) { return q * 260; }     // Pepper Chicken
    private double P65(int q) { return q * 230; }    // Paneer 65
    private double VM(int q) { return q * 180; }     // Veg Manchurian

    // --- KEBABS ---
    private double CTK(int q) { return q * 240; }    // Chicken Tikka Kebab
    private double TCH(int q) { return q * 220; }    // Tandoori Chicken (Half)
    private double TCF(int q) { return q * 400; }    // Tandoori Chicken (Full)
    private double CGK(int q) { return q * 240; }    // Chicken Garlic Kebab

    // --- DESSERTS ---
    private double DKM(int q) { return q * 99; }     // Double Ka Meetha
    private double QKM(int q) { return q * 150; }    // Qubani Ka Meetha
    private double GJ(int q) { return q * 109; }     // Gulab Jamun
    private double GKH(int q) { return q * 129; }    // Gajar Ka Halwa
    private double CHB(int q) { return q * 120; }    // Chocolate Brownie
    private double IC(int q) { return q * 150; }     // Ice Cream
    private double PK(int q) { return q * 119; }     // Pot Kulfi

    // --- BEVERAGES ---
    private double DC(int q) { return q * 25; }      // Diet Coke
    private double TU(int q) { return q * 25; }      // Thums Up
    private double PP(int q) { return q * 25; }      // Pepsi
    
    @Override
    public void menu() {
//        MenuPrinter.printParadiseLogo();
//        MenuPrinter.printMenuBox("PARADISE MENU");
    	System.out.println("Welcome To Paradise Restaurant");
        System.out.println("Press \n1 for BIRYANIS\n2 for STARTERS\n3 for KEBABS\n4 for DESSERTS\n5 for BEVERAGES");

        int n = safeNextInt();

        if (n == 1) {
            System.out.println("1. Chicken Biryani - RS.210\n2. Mutton Biryani - RS.250\n3. Chicken Family Pack - RS.530\n4. Mutton Family Pack - RS.570\n5. Special Chicken Biryani - RS.330\n6. Special Mutton Biryani - RS.370\n7. Veg Biryani - RS.200\n8. Veg Family Pack - RS.380\n9. Veg Supreme Pack - RS.570");
            int s = safeNextInt();
            System.out.println("Enter your quantity");
            if (s == 1) bill += CB(safeNextInt());
            else if (s == 2) bill += MB(safeNextInt());
            else if (s == 3) bill += CBFP(safeNextInt());
            else if (s == 4) bill += MBFP(safeNextInt());
            else if (s == 5) bill += SCB(safeNextInt());
            else if (s == 6) bill += SMB(safeNextInt());
            else if (s == 7) bill += VB(safeNextInt());
            else if (s == 8) bill += VBFP(safeNextInt());
            else if (s == 9) bill += VBSP(safeNextInt());
            else invalidInputAndRepeat();

        } else if (n == 2) {
            System.out.println("1. Chilli Chicken - RS.260\n2. Chicken 65 - RS.250\n3. Pepper Chicken - RS.260\n4. Paneer 65 - RS.230\n5. Veg Manchurian - RS.180");
            int s = safeNextInt();
            System.out.println("Enter your quantity");
            if (s == 1) bill += CC(safeNextInt());
            else if (s == 2) bill += C65(safeNextInt());
            else if (s == 3) bill += PC(safeNextInt());
            else if (s == 4) bill += P65(safeNextInt());
            else if (s == 5) bill += VM(safeNextInt());
            else invalidInputAndRepeat();

        } else if (n == 3) {
            System.out.println("1. Chicken Tikka Kebab - RS.240\n2. Tandoori Chicken(Half) - RS.220\n3. Tandoori Chicken(Full) - RS.400\n4. Chicken Garlic Kebab - RS.240");
            int s = safeNextInt();
            System.out.println("Enter your quantity");
            if (s == 1) bill += CTK(safeNextInt());
            else if (s == 2) bill += TCH(safeNextInt());
            else if (s == 3) bill += TCF(safeNextInt());
            else if (s == 4) bill += CGK(safeNextInt());
            else invalidInputAndRepeat();

        } else if (n == 4) {
            System.out.println("1. Double Ka Meetha - RS.99\n2. Qubani Ka Meetha - RS.150\n3. Gulab Jamun - RS.109\n4. Gajar Ka Halwa - RS.129\n5. Chocolate Brownie - RS.120\n6. Ice Cream - RS.150\n7. Pot Kulfi - RS.119");
            int s = safeNextInt();
            System.out.println("Enter your quantity");
            if (s == 1) bill += DKM(safeNextInt());
            else if (s == 2) bill += QKM(safeNextInt());
            else if (s == 3) bill += GJ(safeNextInt());
            else if (s == 4) bill += GKH(safeNextInt());
            else if (s == 5) bill += CHB(safeNextInt());
            else if (s == 6) bill += IC(safeNextInt());
            else if (s == 7) bill += PK(safeNextInt());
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