import java.util.Scanner;

public class Insurance_Calculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String bt = sc.nextLine().trim();

        float amount = sc.nextFloat();

        int previousClaims = sc.nextInt();

        double premium = 0.0;
        double Charge = 0.0;
        double discount_rate = 0.0;

        if (bt.equalsIgnoreCase("Domestic")) {

            if (amount < 100000) {
                premium = 0.003;   
            } else {
                premium = 0.0025;  
            }

            Charge = 50;

            if (previousClaims == 0) {
                discount_rate = 0.10;   
            }

        }
        else if (bt.equalsIgnoreCase("Commercial")) {

            if (amount < 250000) {
                premium = 0.005;   
            } else {
                premium = 0.0075;  
            }

            Charge = 80;

            if (previousClaims == 0) {
                discount_rate = 0.15;   
            }
        }

        double basePremium = amount * premium;
        double Before_discount = basePremium + Charge;
        double discount = Before_discount * discount_rate;
        double finalPremium = Before_discount - discount;

        System.out.printf("%.2f", finalPremium);

        sc.close();
    }
}
