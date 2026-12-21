import java.util.Scanner;

public class ExactChangeBreakdown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Amount Paid and Fare (in Rs):");
        int paid = sc.nextInt();
        int fare = sc.nextInt();

        int change = paid - fare;
        int remaining = change;

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        StringBuilder result = new StringBuilder();

        for (int note : notes) {
            int count = remaining / note;
            if (count > 0) {
                if (result.length() > 0) {
                    result.append(" | ");
                }
                result.append(note).append("x").append(count);
                remaining = remaining % note;
            }
        }

        System.out.println("Change Owed: Rs " + change + " " + result.toString());

        sc.close();
    }
}