import java.util.Scanner;

public class FreightTarrifCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Zone (N/S/E/W): ");
        char zone = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Weight (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Hazardous (Yes/No): ");
        String haz = sc.next();

        System.out.print("Priority (Yes/No): ");
        String prio = sc.next();

        double rate = 0;
        if (zone == 'N') {
            rate = 12;
        } else if (zone == 'S') {
            rate = 15;
        } else if (zone == 'E') {
            rate = 18;
        } else if (zone == 'W') {
            rate = 14;
        } else {
            System.out.println("Invalid Zone");
            sc.close();
            return;
        }

        double base = weight * rate;
        double heavyFee = 0;
        double hazardFee = 0;

        if (weight > 50) {
            heavyFee = base * 0.10;
        }

        if (haz.equals("yes")) {
            hazardFee = 500;
        }

        double total = base + heavyFee + hazardFee;

        if (prio.equals("yes")) {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f\n", base);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f\n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f\n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f\n", total);

        sc.close();
    }
}
