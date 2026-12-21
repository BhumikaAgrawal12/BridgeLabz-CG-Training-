import java.util.Scanner;

public class SmartThermostat{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter season (S for Summer / W for Winter): ");
        char season = Character.toUpperCase(sc.next().charAt(0));

        System.out.print("Enter current room temperature (C): ");
        double temp = sc.nextDouble();

        String mode;
        String targetTemp;

        if (season == 'S') {
        
            if (temp > 28) {
                mode = "High Cool";
                targetTemp = "22 C";
            } else if (temp >= 23 && temp <= 28) {
                mode = "Eco Cool";
                targetTemp = "24 C";
            } else {
                mode = "Fan Only";
                targetTemp = "No Cooling Needed";
            }
        } else if (season == 'W') {
           
            if (temp < 16) {
                mode = "High Heat";
                targetTemp = "22 C";
            } else if (temp >= 16 && temp <= 22) {
                mode = "Eco Heat";
                targetTemp = "20 C";
            } else {
                mode = "Fan Only";
                targetTemp = "No Heating Needed";
            }
        } else {
            System.out.println("Invalid season! Please enter 'S' or 'W'.");
            sc.close();
            return;
        }

        System.out.println("Active Mode: " + mode);
        System.out.println("Recommended Target Temp: " + targetTemp);

        sc.close();
    }
}