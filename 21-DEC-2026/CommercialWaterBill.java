import java.util.Scanner;

public class CommercialWaterBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Water Usage (in cubic meters):");
        double usage = sc.nextDouble();
        double usageCharge;

        if (usage <= 20) {
            usageCharge = usage * 15;
        } else if (usage <= 50) {
            usageCharge = (20 * 15) + ((usage - 20) * 28);
        } else {
            usageCharge = (20 * 15) + (30 * 28) + ((usage - 50) * 42);
        }

        if (usage < 15) {
            double total = Math.max(0, usageCharge - 100);
            System.out.printf("Usage Charge: Rs %.2f | Rebate: Rs 100.00 | Total: Rs %.2f%n", usageCharge, total);
        } else if (usage > 60) {
            double levy = usageCharge * 0.12;
            double total = usageCharge + levy;
            System.out.printf("Usage Charge: Rs %.2f | Levy (12%%): Rs %.2f | Total: Rs %.2f%n", usageCharge, levy, total);
        } else {
            System.out.printf("Usage Charge: Rs %.2f | Total: Rs %.2f%n", usageCharge, usageCharge);
        }

        sc.close();
    }
}