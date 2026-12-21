import java.util.Scanner;

public class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter room type (S/D/U): ");
        char roomType = Character.toUpperCase(sc.next().charAt(0));

        System.out.print("Enter number of nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season (Yes/No): ");
        String peakSeason = sc.next();

        System.out.print("Weekend (Yes/No): ");
        String weekend = sc.next();

        System.out.print("Breakfast (Yes/No): ");
        String breakfast = sc.next();

        double baseRate;
        switch (roomType) {
            case 'S':
                baseRate = 2500;
                break;
            case 'D':
                baseRate = 4000;
                break;
            case 'U':
                baseRate = 7000;
                break;
            default:
                System.out.println("Invalid room type! Use S, D, or U.");
                sc.close();
                return;
        }

        double nightlyRate = baseRate;

        if (peakSeason.equalsIgnoreCase("Yes")) {
            nightlyRate += baseRate * 0.25;
        }

        if (weekend.equalsIgnoreCase("Yes")) {
            nightlyRate += 500;
        }

        if (breakfast.equalsIgnoreCase("Yes")) {
            nightlyRate += 350;
        }

        double totalBill = nightlyRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, totalBill);

        sc.close();
    }
}