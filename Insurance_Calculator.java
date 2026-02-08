import java.util.Scanner;

public class Insurance_Calculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String bt = sc.nextLine().trim();

        double amount = sc.nextDouble();

        int previousClaims = sc.nextInt();

        double premiumRate = 0.0;
        double processingCharge = 0.0;
        double discountRate = 0.0;

        if (bt.equalsIgnoreCase("Domestic")) {

            if (amount < 100000) {
                premiumRate = 0.003;   
            } else {
                premiumRate = 0.0025;  
            }

            processingCharge = 50;

            if (previousClaims == 0) {
                discountRate = 0.10;   
            }

        }
        else if (bt.equalsIgnoreCase("Commercial")) {

            if (amount < 250000) {
                premiumRate = 0.005;   
            } else {
                premiumRate = 0.0075;  
            }

            processingCharge = 80;

            if (previousClaims == 0) {
                discountRate = 0.15;   
            }
        }

        double basePremium = amount * premiumRate;
        double totalBeforeDiscount = basePremium + processingCharge;
        double discount = totalBeforeDiscount * discountRate;
        double finalPremium = totalBeforeDiscount - discount;

        System.out.printf("%.2f", finalPremium);

        sc.close();
    }
}
