import java.util.Scanner;

public class TrainArrivalTime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Departure Time (hour minute) and Duration (in minutes):");
        int hour = sc.nextInt();
        int minute = sc.nextInt();
        int duration = sc.nextInt();

        int totalMinutes = (hour * 60 + minute) + duration;
        int daysAhead = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        if (daysAhead == 0) {
            System.out.printf("Arrival Time: %02d:%02d%n", arrivalHour, arrivalMinute);
        } else if (daysAhead == 1) {
            System.out.printf("Arrival Time: %02d:%02d (+%d day)%n", arrivalHour, arrivalMinute, daysAhead);
        } else {
            System.out.printf("Arrival Time: %02d:%02d (+%d days)%n", arrivalHour, arrivalMinute, daysAhead);
        }

        sc.close();
    }
}