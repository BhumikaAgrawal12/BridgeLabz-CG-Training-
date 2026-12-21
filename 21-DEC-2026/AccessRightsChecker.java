import java.util.Scanner;

public class AccessRightsChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Access Rights Code (0-7):");
        int code = sc.nextInt();
        int temp = code;

        String canView = "No";
        String canEdit = "No";
        String canDelete = "No";
        
        if (temp >= 4) {
            canDelete = "Yes";
            temp = temp - 4;
        }
        if (temp >= 2) {
            canEdit = "Yes";
            temp = temp - 2;
        }
        if (temp >= 1) {
            canView = "Yes";
            temp = temp - 1;
        }

        System.out.println("Code " + code + " -> View: " + canView + " | Edit: " + canEdit + " | Delete: " + canDelete);

        sc.close();
    }
}