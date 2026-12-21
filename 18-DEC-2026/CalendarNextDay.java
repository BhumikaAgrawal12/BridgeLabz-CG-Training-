import java.util.Scanner;

public class CalendarNextDay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Current Date (DD-MM-YYYY): ");
        String input = sc.next();

        String[] parts = input.split("-");
        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        boolean isLeap = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);

        int daysInMonth = 31;
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            daysInMonth = 30;
        } else if (month == 2) {
            if (isLeap) {
                daysInMonth = 29;
            } else {
                daysInMonth = 28;
            }
        }

        if (day < daysInMonth) {
            day++;
        } else {
            day = 1;
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%04d\n", day, month, year);

        sc.close();
    }
}